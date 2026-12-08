/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.sql.Connection;
import dal.DBContext;
import dao.AccountDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Account;

/**
 * Servlet xử lý chức năng Đăng nhập người dùng
 */
@WebServlet(name = "LoginServlet", urlPatterns = { "/login" })
public class LoginServlet extends HttpServlet {

    /**
     * Xử lý hiển thị trang đăng nhập (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Mặc định chuyển đến login.jsp nếu truy cập qua GET
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    /**
     * Xử lý xác thực đăng nhập (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Loại bỏ khoảng trắng thừa
        if (email != null)
            email = email.trim();
        if (password != null)
            password = password.trim();

        // Khởi tạo kết nối và DAO
        Connection conn = (Connection) DBContext.getConnection();
        AccountDAO dao = new AccountDAO((java.sql.Connection) conn);

        // 
//        dao.downgradeExpiredAccounts();

        // Kiểm tra thông tin đăng nhập
        Account account = dao.login(email, password);

        if (account != null) {
            // Đăng nhập thành công: Lưu thông tin vào Session
            HttpSession session = request.getSession();
            session.setAttribute("account", account);

            // Ghi lại lịch sử đăng nhập vào CSDL
            try {
                dao.logLogin(account.getId());
            } catch (Exception ignored) {}

            // Chuyển hướng về trang chủ
            response.sendRedirect("home");

        } else {
            // Đăng nhập thất bại: Quay lại trang đăng nhập với thông báo lỗi
            request.setAttribute("error", "Sai email hoặc mật khẩu!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }

        // Đóng kết nối
        try {
            if (conn != null) conn.close();
        } catch (Exception e) {}
    }

    /**
     * Trả về thông tin giới thiệu Servlet
     */
    @Override
    public String getServletInfo() {
        return "Servlet xử lý Đăng nhập";
    }
}
