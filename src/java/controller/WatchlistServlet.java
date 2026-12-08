package controller;

import dal.DBContext;
import dao.WatchlistDAO;
import dao.CategoryDAO;
import model.Account;
import model.Movie;
import model.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

/**
 * Servlet hiển thị danh sách các phim mà người dùng đã đánh dấu là Yêu thích
 */
@WebServlet(name = "WatchlistServlet", urlPatterns = { "/watchlist" })
public class WatchlistServlet extends HttpServlet {

    /**
     * Lấy danh sách phim yêu thích từ CSDL và hiển thị (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Yêu cầu đăng nhập trước khi xem danh sách này
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            Connection conn = DBContext.getConnection();
            WatchlistDAO watchlistDao = new WatchlistDAO(conn);
            CategoryDAO catDao = new CategoryDAO(conn);

            // Truy vấn CSDL để lấy phim yêu thích của User ID hiện tại
            List<Movie> savedMovies = watchlistDao.getWatchlist(acc.getId());
            List<Category> categories = catDao.getAllCategories();

            // Truyền dữ liệu sang trang giao diện
            request.setAttribute("savedMovies", savedMovies);
            request.setAttribute("categories", categories);

            // Kiểm tra các thông báo lỗi hoặc thành công trong session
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

            request.getRequestDispatcher("watchlist.jsp").forward(request, response);

            if (conn != null) conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }
}
