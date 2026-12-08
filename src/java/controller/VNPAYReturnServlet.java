package controller;

import com.vnpay.common.Config;
import dal.DBContext;
import dao.AccountDAO;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Account;

/**
 * Servlet xử lý kết quả trả về từ VNPay
 */
@WebServlet(name = "VNPAYReturnServlet", urlPatterns = {"/vnpay-return"})
public class VNPAYReturnServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        Map fields = new HashMap();
        for (Enumeration params = request.getParameterNames(); params.hasMoreElements();) {
            String fieldName = (String) params.nextElement();
            String fieldValue = request.getParameter(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                fields.put(fieldName, fieldValue);
            }
        }

        String vnp_SecureHash = request.getParameter("vnp_SecureHash");
        if (fields.containsKey("vnp_SecureHashType")) {
            fields.remove("vnp_SecureHashType");
        }
        if (fields.containsKey("vnp_SecureHash")) {
            fields.remove("vnp_SecureHash");
        }
        
        // Build hash validation correctly
        java.util.List fieldNames = new java.util.ArrayList(fields.keySet());
        java.util.Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        java.util.Iterator itr = fieldNames.iterator();
        while (itr.hasNext()) {
            String fieldName = (String) itr.next();
            String fieldValue = (String) fields.get(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                hashData.append(fieldName);
                hashData.append('=');
                hashData.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                if (itr.hasNext()) {
                    hashData.append('&');
                }
            }
        }
        String signValue = Config.hmacSHA512(Config.secretKey, hashData.toString());
        if (signValue.equals(vnp_SecureHash)) {
            String txnStatus = request.getParameter("vnp_TransactionStatus");
            String txnRef = request.getParameter("vnp_TxnRef");
            String orderInfo = request.getParameter("vnp_OrderInfo");
            
            if (orderInfo != null && orderInfo.startsWith("Up:") && txnRef != null) {
                try {
                    String[] parts = orderInfo.split(":");
                    if (parts.length >= 4) {
                        int userId = Integer.parseInt(parts[1]);
                        String type = parts[2];
                        int months = "VIP".equals(type) ? 6 : ("SVIP".equals(type) ? 12 : 0);
                        java.math.BigDecimal amount = new java.math.BigDecimal("VIP".equals(type) ? 150000 : 200000);
                        String originalTxnRef = parts[3];

                        if (txnRef.equals(originalTxnRef)) {
                            Connection conn = DBContext.getConnection();
                            dao.OrderDAO orderDao = new dao.OrderDAO(conn);
                            
                            if ("00".equals(txnStatus)) {
                                // --- THANH TOÁN THÀNH CÔNG ---
                                if (!orderDao.isTransactionExists(txnRef)) {
                                    orderDao.createOrder(userId, type, months, amount, "PAID", "VNPAY", txnRef);
                                    
                                    AccountDAO accountDao = new AccountDAO(conn);
                                    boolean upgradeSuccess = accountDao.upgradeAccount(userId, type, months);
                                    
                                    if (upgradeSuccess) {
                                        // Cập nhật session nếu tài khoản hiện tại khớp
                                        Account currentAcc = (Account) session.getAttribute("account");
                                        if (currentAcc != null && currentAcc.getId() == userId) {
                                            Account updatedAcc = accountDao.login(currentAcc.getEmail(), currentAcc.getPassword());
                                            if (updatedAcc != null) session.setAttribute("account", updatedAcc);
                                        }
                                        session.setAttribute("message", "Thanh toán thành công! Gói " + type + " đã được kích hoạt.");
                                    } else {
                                        session.setAttribute("error", "Đã thanh toán nhưng kích hoạt gói thất bại. Vui lòng liên hệ Admin.");
                                    }
                                } else {
                                    session.setAttribute("message", "Giao dịch này đã được ghi nhận trước đó.");
                                }
                            } else {
                                // --- THANH TOÁN THẤT BẠI HOẶC HỦY ---
                                if (!orderDao.isTransactionExists(txnRef)) {
                                    // Ghi nhận thất bại vào DB để admin theo dõi
                                    orderDao.createOrder(userId, type, 0, amount, "FAILED", "VNPAY", txnRef);
                                }
                                session.setAttribute("error", "Giao dịch không thành công hoặc đã bị hủy (Mã lỗi: " + txnStatus + ").");
                            }
                            if (conn != null) conn.close();
                        } else {
                            session.setAttribute("error", "Dữ liệu giao dịch (TxnRef) không khớp.");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    session.setAttribute("error", "Lỗi xử lý kết quả thanh toán: " + e.getMessage());
                }
            } else {
                session.setAttribute("error", "Thông tin đơn hàng không hợp lệ.");
            }
        } else {
            session.setAttribute("error", "Chữ ký xác thực (Secure Hash) không hợp lệ.");
        }

        response.sendRedirect("profile");
    }
}
