/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet xử lý chức năng Đăng xuất người dùng
 */
@WebServlet(name = "LogoutServlet", urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {

    /**
     * Thực hiện đăng xuất bằng cách hủy Session (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Hủy bỏ toàn bộ dữ liệu trong Session hiện tại
        request.getSession().invalidate();
        // Chuyển hướng người dùng về trang đăng nhập
        response.sendRedirect("login.jsp");
    }

    /**
     * Trả về thông tin giới thiệu Servlet
     */
    @Override
    public String getServletInfo() {
        return "Servlet xử lý Đăng xuất";
    }
}
