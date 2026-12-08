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
 * Servlet xử lý chức năng thay đổi mật khẩu từ trang riêng biệt
 */
@WebServlet(name = "ChangePasswordServlet", urlPatterns = { "/change-password" })
public class ChangePasswordServlet extends HttpServlet {

    /**
     * Hiển thị giao diện đổi mật khẩu (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        // Kiểm tra đăng nhập
        if (session.getAttribute("account") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.getRequestDispatcher("change-password.jsp").forward(request, response);
    }

    /**
     * Xử lý xác nhận đổi mật khẩu (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String oldPassword = request.getParameter("oldPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        if (oldPassword != null)
            oldPassword = oldPassword.trim();
        if (newPassword != null)
            newPassword = newPassword.trim();

        // Xác thực mật khẩu hiện tại
        if (!acc.getPassword().equals(oldPassword)) {
            request.setAttribute("error", "Mật khẩu cũ không đúng!");
            request.getRequestDispatcher("change-password.jsp").forward(request, response);
            return;
        }

        // Xác thực mật khẩu mới trùng khớp
        if (newPassword == null || confirmPassword == null || !newPassword.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu mới không khớp!");
            request.getRequestDispatcher("change-password.jsp").forward(request, response);
            return;
        }

        Connection conn = DBContext.getConnection();
        AccountDAO accountDAO = new AccountDAO(conn);

        // Thực hiện cập nhật vào CSDL
        boolean success = accountDAO.updatePassword(acc.getId(), newPassword);

        try {
            if (conn != null)
                conn.close();
        } catch (Exception e) {     
            e.printStackTrace();
        }

        if (success) {
            // Cập nhật thành công: lưu vào session và thông báo
            acc.setPassword(newPassword);
            session.setAttribute("account", acc);
            session.setAttribute("message", "Đổi mật khẩu thành công!");
            response.sendRedirect("profile");
        } else {
            // Lỗi hệ thống
            request.setAttribute("error", "Đổi mật khẩu thất bại. Lỗi hệ thống.");
            request.getRequestDispatcher("change-password.jsp").forward(request, response);
        }
    }
}
