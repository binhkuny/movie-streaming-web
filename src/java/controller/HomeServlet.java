/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.DBContext;
import dal.MovieDAO;
import dao.CategoryDAO;
import model.Movie;
import model.Category;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

/**
 * Servlet xử lý trang chủ của hệ thống phim
 */
@WebServlet(name = "HomeServlet", urlPatterns = { "/home" })
public class HomeServlet extends HttpServlet {

    /**
     * Hiển thị danh sách phim, tìm kiếm và phân trang (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        Connection conn = DBContext.getConnection();
        MovieDAO movieDao = new MovieDAO(conn);
        CategoryDAO catDao = new CategoryDAO(conn);

        // --- LẤY THAM SỐ LỌC VÀ TÌM KIẾM ---
        String keyword = request.getParameter("search");
        String categoryIdStr = request.getParameter("categoryId");
        String typeStr = request.getParameter("type");
        String country = request.getParameter("country");
        String yearStr = request.getParameter("year");
        String isFreeStr = request.getParameter("isFree");

        // --- THIẾT LẬP PHÂN TRANG ---
        int pageSize = 8; // Số lượng phim hiển thị trên một trang
        int currentPage = 1;
        String pageStr = request.getParameter("page");
        if (pageStr != null && !pageStr.isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageStr);
            } catch (NumberFormatException e) {
                currentPage = 1;
            }
        }

        // Chuyển đổi kiểu dữ liệu cho Filter
        Integer categoryId = null;
        if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
            try {
                categoryId = Integer.parseInt(categoryIdStr);
            } catch (NumberFormatException e) { }
        }

        Integer type = null;
        if (typeStr != null && !typeStr.isEmpty()) {
            try {
                type = Integer.parseInt(typeStr);
            } catch (NumberFormatException e) { }
        }

        Integer year = null;
        if (yearStr != null && !yearStr.isEmpty()) {
            try {
                year = Integer.parseInt(yearStr);
            } catch (NumberFormatException e) { }
        }

        Boolean isFree = null;
        if ("0".equals(isFreeStr)) isFree = false;
        else if ("1".equals(isFreeStr)) isFree = true;
        
        if (keyword != null)
            keyword = keyword.trim();
        if (country != null)
            country = country.trim();

        // --- TRUY VẤN DỮ LIỆU ---
        // Lấy danh sách phim theo tiêu chí và trang hiện tại
        List<Movie> list = movieDao.getMoviesPaginated(currentPage, pageSize, keyword, categoryId, type, country, year, isFree);
        // Tính toán tổng số trang
        int totalMovies = movieDao.countMovies(keyword, categoryId, type, country, year, isFree);
        int totalPages = (int) Math.ceil((double) totalMovies / pageSize);

        // Lấy dữ liệu cho các thành phần UI khác
        List<Category> categories = catDao.getAllCategories();
        List<Movie> trendingMovies = movieDao.getTrendingMovies(10);
        List<Movie> featureMovies = trendingMovies; // Dùng chung dữ liệu Trending cho Phim Hot

        // --- XỬ LÝ THÔNG BÁO TỪ SESSION (Flash Messages) ---
        String error = (String) session.getAttribute("error");
        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute("error");
        }
        String message = (String) session.getAttribute("message");
        if (message != null) {
            request.setAttribute("message", message);
            session.removeAttribute("message");
        }

        // --- CHUYỂN DỮ LIỆU SANG TRANG JSP ---
        request.setAttribute("movies", list);
        request.setAttribute("categories", categories);
        request.setAttribute("keyword", keyword != null ? keyword : "");
        request.setAttribute("categoryId", categoryId);
        request.setAttribute("type", type);
        request.setAttribute("country", country);
        request.setAttribute("year", year);
        request.setAttribute("isFree", isFreeStr);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("trendingMovies", trendingMovies);
        request.setAttribute("featureMovies", featureMovies);

        request.getRequestDispatcher("home.jsp").forward(request, response);
    }

    /**
     * Trả về thông tin mô tả Servlet
     * @return 
     */
    @Override
    public String getServletInfo() {
        return "Servlet quản lý Trang chủ";
    }
}
