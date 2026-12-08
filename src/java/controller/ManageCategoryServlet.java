package controller;

import dal.DBContext;
import dao.CategoryDAO;
import model.Account;
import model.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * Servlet quản lý các thể loại phim (Admin)
 */
@WebServlet(name = "ManageCategoryServlet", urlPatterns = {"/manage-category"})
public class ManageCategoryServlet extends HttpServlet {

    /**
     * Hiển thị danh sách thể loại và xử lý hành động xóa qua GET
     * @param request
     * @param response
     * @throws jakarta.servlet.ServletException
     * @throws java.io.IOException
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Bảo mật
        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("home");
            return;
        }

        // Lấy thông báo lỗi từ session (nếu có)
        String error = (String) session.getAttribute("error");
        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute("error");
        }

        Connection conn = DBContext.getConnection();
        CategoryDAO catDao = new CategoryDAO(conn);

        // --- XỬ LÝ XÓA THỂ LOẠI ---
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                // Kiểm tra ràng buộc: Thể loại chỉ được xóa nếu không có phim nào dùng nó
                if (catDao.hasMovies(id)) {
                    session.setAttribute("error", "Không thể xóa thể loại này vì vẫn còn phim thuộc về nó!");
                } else {
                    catDao.deleteCategory(id);
                }
            } catch (Exception e) {
                e.printStackTrace();
                session.setAttribute("error", "Có lỗi xảy ra trong quá trình xóa.");
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
            }
            response.sendRedirect("manage-category");
            return;
        }

        // Lấy danh sách mới nhất để hiển thị
        List<Category> categories = catDao.getAllCategories();
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("manage-category.jsp").forward(request, response);

        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
        }
    }

    /**
     * Xử lý thêm mới hoặc cập nhật tên thể loại (POST)
     *
     * @param request
     * @param response
     * @throws jakarta.servlet.ServletException
     * @throws java.io.IOException
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("home");
            return;
        }

        String action = request.getParameter("action");
        Connection conn = DBContext.getConnection();
        CategoryDAO catDao = new CategoryDAO(conn);

        try {
            if ("add".equals(action)) {
                // Thêm mới thể loại
                String name = request.getParameter("name");
                if (name != null && !name.trim().isEmpty()) {
                    catDao.addCategory(name.trim());
                }
            } else if ("update".equals(action)) {
                // Cập nhật tên thể loại hiện có
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                if (name != null && !name.trim().isEmpty()) {
                    catDao.updateCategory(id, name.trim());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Có lỗi xảy ra trong quá trình xử lý.");
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }

        response.sendRedirect("manage-category");
    }
}
