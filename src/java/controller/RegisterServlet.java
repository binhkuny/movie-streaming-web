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

/**
 * Servlet xử lý chức năng Đăng ký tài khoản người dùng mới
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    /**
     * Hiển thị trang đăng ký (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    /**
     * Xử lý dữ liệu đăng ký người dùng gửi lên (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        // Lấy thông tin từ form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirm_password");

        // Chuẩn hóa chuỗi nhập vào
        if (name != null) name = name.trim();
        if (email != null) email = email.trim();
        if (password != null) password = password.trim();

        // Kiểm tra mật khẩu khớp
        if (password == null || confirmPassword == null || !password.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu không khớp!");
            request.setAttribute("name", name);
            request.setAttribute("email", email);
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        Connection conn = DBContext.getConnection();
        AccountDAO accountDAO = new AccountDAO(conn);

        // Kiểm tra email đã tồn tại hay chưa
        if (accountDAO.checkAccountExist(email)) {
             request.setAttribute("error", "Email đã tồn tại!");
             request.setAttribute("name", name);
             request.setAttribute("email", email);
             request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
             // Thực hiện đăng ký
             boolean success = accountDAO.register(name, email, password);
             if (success) {
                  // Đăng ký thành công -> Chuyển hướng sang trang đăng nhập
                  response.sendRedirect("login.jsp");
             } else {
                  request.setAttribute("error", "Đăng ký thất bại do lỗi hệ thống.");
                  request.getRequestDispatcher("register.jsp").forward(request, response);
             }
        }
        
        // Đóng kết nối CSDL
        try {
            if (conn != null) conn.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
