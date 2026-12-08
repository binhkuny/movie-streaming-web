/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Account;
import model.LoginHistory;

public class AccountDAO {
    private Connection conn;

    /**
     * Khởi tạo AccountDAO với kết nối cơ sở dữ liệu
     * @param conn Kết nối SQL
     */
    public AccountDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Thực hiện kiểm tra đăng nhập người dùng
     * @param email Email tài khoản
     * @param password Mật khẩu
     * @return Đối tượng Account nếu thành công, null nếu thất bại
     */
    public Account login(String email, String password) {
        String sql = "SELECT * FROM Account WHERE email = ? AND password = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Account(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("account_status"),
                        rs.getDate("expiration_date"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Kiểm tra xem email đã tồn tại trong hệ thống chưa
     * @param email Email cần kiểm tra
     * @return true nếu đã tồn tại, false nếu chưa
     */
    public boolean checkAccountExist(String email) {
        String sql = "SELECT * FROM Account WHERE email = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đăng ký tài khoản người dùng mới (Mặc định quyền là 'User')
     * @param name Tên người dùng
     * @param email Email
     * @param password Mật khẩu
     * @return true nếu đăng ký thành công
     */
    public boolean register(String name, String email, String password) {
        String sql = "INSERT INTO Account (name, email, password, role) VALUES (?, ?, ?, 'User')";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật mật khẩu mới cho tài khoản
     * @param accountId ID của tài khoản
     * @param newPassword Mật khẩu mới
     * @return true nếu cập nhật thành công
     */
    public boolean updatePassword(int accountId, String newPassword) {
        String sql = "UPDATE Account SET password = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, newPassword);
            ps.setInt(2, accountId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Ghi lại lịch sử đăng nhập của người dùng
     */
    public void logLogin(int accountId) {
        String sql = "INSERT INTO LoginHistory (accountId) VALUES (?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, accountId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Lấy tất cả lịch sử đăng nhập (kèm thông tin tài khoản)
     */
    public List<LoginHistory> getAllLoginHistory() {
        List<LoginHistory> list = new ArrayList<>();
        String sql = "SELECT lh.id, lh.loginTime, a.id AS accountId, a.name, a.email, a.role "
                + "FROM LoginHistory lh JOIN Account a ON lh.accountId = a.id "
                + "ORDER BY lh.loginTime DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                LoginHistory h = new LoginHistory();
                h.setId(rs.getInt("id"));
                h.setAccountId(rs.getInt("accountId"));
                h.setAccountName(rs.getString("name"));
                h.setAccountEmail(rs.getString("email"));
                h.setAccountRole(rs.getString("role"));
                h.setLoginTime(rs.getTimestamp("loginTime"));
                list.add(h);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Xóa một bản ghi lịch sử đăng nhập theo ID
     */
    public boolean deleteLoginHistory(int id) {
        String sql = "DELETE FROM LoginHistory WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xóa tất cả lịch sử đăng nhập
     */
    public boolean clearAllLoginHistory() {
        String sql = "DELETE FROM LoginHistory";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeUpdate() >= 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đếm số lượng tài khoản
     */
    public int countAccounts() {
        String sql = "SELECT COUNT(*) FROM Account";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Lấy tất cả tài khoản
     */
    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM Account ORDER BY id DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Account(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("account_status"),
                        rs.getDate("expiration_date")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Xóa tài khoản và dữ liệu liên quan
     */
    public boolean deleteAccount(int id) {
        try {
            conn.setAutoCommit(false); // Bắt đầu transaction

            // Xóa Lịch sử đăng nhập
            String sqlLH = "DELETE FROM LoginHistory WHERE accountId = ?";
            PreparedStatement psLH = conn.prepareStatement(sqlLH);
            psLH.setInt(1, id);
            psLH.executeUpdate();

            // Xóa Đánh giá (Review) - Đã có Cascade trong SQL nhưng xóa thủ công cho chắc
            String sqlRV = "DELETE FROM Review WHERE accountId = ?";
            PreparedStatement psRV = conn.prepareStatement(sqlRV);
            psRV.setInt(1, id);
            psRV.executeUpdate();

            // Xóa Watchlist
            String sqlWL = "DELETE FROM Watchlist WHERE account_id = ?";
            PreparedStatement psWL = conn.prepareStatement(sqlWL);
            psWL.setInt(1, id);
            psWL.executeUpdate();

            // Xóa Orders (Bảng này chưa có Cascade trong SQL)
            String sqlORD = "DELETE FROM Orders WHERE accountId = ?";
            PreparedStatement psORD = conn.prepareStatement(sqlORD);
            psORD.setInt(1, id);
            psORD.executeUpdate();

            // Xóa chính tài khoản
            String sqlAcc = "DELETE FROM Account WHERE id = ?";
            PreparedStatement psAcc = conn.prepareStatement(sqlAcc);
            psAcc.setInt(1, id);
            int affected = psAcc.executeUpdate();

            conn.commit();
            conn.setAutoCommit(true);
            return affected > 0;

        } catch (Exception e) {
            try {
                conn.rollback();
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
        return false;
    }

 
//    public void downgradeExpiredAccounts() {
//        String sql = "UPDATE Account SET account_status = 'Free', expiration_date = NULL " +
//                     "WHERE expiration_date IS NOT NULL AND expiration_date < GETDATE()";
//        try {
//            PreparedStatement ps = conn.prepareStatement(sql);
//            ps.executeUpdate();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    
    /**
     * Nâng cấp tài khoản lên VIP hoặc SVIP
     */
    public boolean upgradeAccount(int accountId, String type, int months) {
        String getSql = "SELECT expiration_date FROM Account WHERE id = ?";
        java.sql.Date newExpireDate = null;
        try {
            PreparedStatement ps = conn.prepareStatement(getSql);
            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                java.sql.Date currentExpire = rs.getDate("expiration_date");
                java.util.Calendar cal = java.util.Calendar.getInstance();
                if (currentExpire != null && currentExpire.after(new java.util.Date())) {
                    cal.setTime(currentExpire); // Gia hạn thêm từ ngày cũ
                } else {
                    cal.setTime(new java.util.Date()); // Bắt đầu tính từ hôm nay
                }
                cal.add(java.util.Calendar.MONTH, months);
                newExpireDate = new java.sql.Date(cal.getTimeInMillis());
            }
        } catch (Exception e) { 
            e.printStackTrace(); 
            return false; 
        }

        if (newExpireDate != null) {
            String updateSql = "UPDATE Account SET account_status = ?, expiration_date = ? WHERE id = ?";
            try {
                PreparedStatement ps = conn.prepareStatement(updateSql);
                ps.setString(1, type);
                ps.setDate(2, newExpireDate);
                ps.setInt(3, accountId);
                return ps.executeUpdate() > 0;
            } catch (Exception e) { 
                e.printStackTrace(); 
            }
        }
        return false;
    }
}
