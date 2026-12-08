package controller;

import dal.DBContext;
import dao.WatchlistDAO;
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
 * Servlet xử lý việc thêm hoặc xóa phim khỏi danh sách Yêu thích của người dùng
 */
@WebServlet(name = "ToggleWatchlistServlet", urlPatterns = { "/toggle-watchlist" })
public class ToggleWatchlistServlet extends HttpServlet {

    /**
     * Xử lý yêu cầu đảo trạng thái Yêu thích (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Yêu cầu người dùng đăng nhập để sử dụng tính năng này
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int movieId = Integer.parseInt(request.getParameter("movieId"));
            String action = request.getParameter("action"); // Tham số xác định: "add" (thêm) hoặc "remove" (xóa)

            Connection conn = DBContext.getConnection();
            WatchlistDAO dao = new WatchlistDAO(conn);

            if ("add".equals(action)) {
                // Thêm phim vào CSDL watchlist
                dao.addToWatchlist(acc.getId(), movieId);
                session.setAttribute("message", "Đã thêm phim vào danh sách Yêu thích.");
            } else if ("remove".equals(action)) {
                // Xóa phim khỏi CSDL watchlist
                dao.removeFromWatchlist(acc.getId(), movieId);
                session.setAttribute("message", "Đã bỏ phim khỏi danh sách Yêu thích.");
            }

            if (conn != null) conn.close();

            // Quay trở lại trang trước đó nếu có (Referer header)
            String referer = request.getHeader("Referer");
            if (referer != null) {
                response.sendRedirect(referer);
            } else {
                response.sendRedirect("movie-detail?id=" + movieId);
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Lỗi xử lý Data Yêu thích.");
            response.sendRedirect("home");
        }
    }
}
