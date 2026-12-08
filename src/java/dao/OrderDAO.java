package dao;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import model.Order;

public class OrderDAO {
    private Connection conn;

    public OrderDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Tạo một đơn hàng mới và trả về ID của đơn đó
     */
    public int createOrder(int accountId, String packageName, int durationMonths, BigDecimal amount, String status, String paymentMethod, String orderInfo) {
        String sql = "INSERT INTO Orders (accountId, packageName, orderDate, expirationDate, amount, status, paymentMethod, orderInfo) " +
                     "VALUES (?, ?, GETDATE(), DATEADD(month, ?, ISNULL((SELECT expiration_date FROM Account WHERE id = ? AND expiration_date > GETDATE()), GETDATE())), ?, ?, ?, ?)";
        
        int orderId = -1;
        try {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, accountId);
            ps.setString(2, packageName);
            ps.setInt(3, durationMonths);
            ps.setInt(4, accountId); // for the subquery checking existing expiration
            ps.setBigDecimal(5, amount);
            ps.setString(6, status);
            ps.setString(7, paymentMethod);
            ps.setString(8, orderInfo);
            
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                orderId = rs.getInt(1); // Mssql returns key as numeric
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orderId;
    }

    /**
     * Cập nhật trạng thái đơn hàng (PAID/FAILED)
     */
    public boolean updateOrderStatus(int orderId, String status) {
        String sql = "UPDATE Orders SET status = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Lấy Order dựa theo ID (sử dụng khi callback VNPay)
     */
    public Order getOrderById(int orderId) {
        String sql = "SELECT * FROM Orders WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Order(
                    rs.getInt("id"),
                    rs.getInt("accountId"),
                    rs.getString("packageName"),
                    rs.getTimestamp("orderDate"),
                    rs.getTimestamp("expirationDate"),
                    rs.getBigDecimal("amount"),
                    rs.getString("status"),
                    rs.getString("paymentMethod"),
                    rs.getString("orderInfo")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Kiểm tra xem mã giao dịch đã tồn tại chưa (chống duplicate khi reload trang)
     */
    public boolean isTransactionExists(String txnRef) {
        String sql = "SELECT id FROM Orders WHERE orderInfo = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txnRef);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return true;
        } catch (Exception e) {}
        return false;
    }
    
    /**
     * Lấy toàn bộ lịch sử giao dịch (đơn hàng)
     */
    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM Orders ORDER BY orderDate DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setAccountId(rs.getInt("accountId"));
                order.setPackageName(rs.getString("packageName"));
                order.setOrderDate(rs.getTimestamp("orderDate"));
                order.setExpirationDate(rs.getTimestamp("expirationDate"));
                order.setAmount(rs.getBigDecimal("amount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMethod(rs.getString("paymentMethod"));
                order.setOrderInfo(rs.getString("orderInfo"));
                list.add(order);
            }
        } catch (Exception e) {}
        return list;
    }

    /**
     * Xóa một giao dịch
     */
    public boolean deleteOrder(int orderId) {
        String sql = "DELETE FROM Orders WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, orderId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }
}
