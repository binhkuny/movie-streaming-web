package controller;

import dal.DBContext;
import dao.AccountDAO;
import java.io.IOException;
import java.sql.Connection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Account;

/**
 * Servlet hiển thị và cập nhật thông tin cá nhân (Profile) của người dùng
 */
@WebServlet(name = "ProfileServlet", urlPatterns = { "/profile" })
public class ProfileServlet extends HttpServlet {

    /**
     * Hiển thị trang thông tin cá nhân (GET) - Yêu cầu đăng nhập
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        // Kiểm tra xem người dùng đã đăng nhập chưa
        if (session.getAttribute("account") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        // Chuyển hướng đến file JSP hiển thị Profile
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    /**
     * Xử lý yêu cầu đổi mật khẩu từ trang Profile (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Bảo mật: Kiểm tra Session lại lần nữa
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Lấy dữ liệu mật khẩu từ form
        String oldPassword = request.getParameter("oldPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        // Chuẩn hóa dữ liệu
        if (oldPassword != null)
            oldPassword = oldPassword.trim();
        if (newPassword != null)
            newPassword = newPassword.trim();

        // Kiểm tra tính chính xác của mật khẩu cũ
        if (!oldPassword.equals(acc.getPassword())) {
            request.setAttribute("error", "Mật khẩu cũ không đúng!");
            request.getRequestDispatcher("profile.jsp").forward(request, response);
            return;
        }

        // Kiểm tra khớp mật khẩu mới
        if (newPassword == null || confirmPassword == null || !newPassword.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu mới không khớp!");
            request.getRequestDispatcher("profile.jsp").forward(request, response);
            return;
        }

        // Kết nối CSDL và thực hiện cập nhật
        Connection conn = DBContext.getConnection();
        AccountDAO accountDAO = new AccountDAO(conn);

        boolean success = accountDAO.updatePassword(acc.getId(), newPassword);

        if (success) {
            // Cập nhật lại mật khẩu trong Session để đồng bộ
            acc.setPassword(newPassword);
            session.setAttribute("account", acc);
            request.setAttribute("message", "Đổi mật khẩu thành công!");
        } else {
            request.setAttribute("error", "Đổi mật khẩu thất bại. Lỗi hệ thống.");
        }

        // Giải phóng tài nguyên
        try {
            if (conn != null)
                conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Quay lại trang Profile để hiển thị kết quả
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }
}
