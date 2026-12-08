package controller;

import dal.DBContext;
import dal.MovieDAO;
import model.Account;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;

/**
 * Servlet xử lý việc xóa phim (Admin)
 */
@WebServlet(name = "DeleteMovieServlet", urlPatterns = { "/delete-movie" })
public class DeleteMovieServlet extends HttpServlet {

    /**
     * Thực hiện xóa phim dựa trên ID (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Kiểm tra quyền Admin
        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // Lấy ID phim từ tham số URL
            int id = Integer.parseInt(request.getParameter("id"));
            Connection conn = DBContext.getConnection();
            MovieDAO dao = new MovieDAO(conn);
            
            // Xóa phim khỏi CSDL
            dao.deleteMovie(id);
            conn.close();
            
            response.sendRedirect("home");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home?error=deleteFailed");
        }
    }
}
