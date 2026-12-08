package controller;

import dal.DBContext;
import dal.MovieDAO;
import dao.CategoryDAO;
import dao.ReviewDAO;
import model.Movie;
import model.Category;
import model.Review;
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
 * Servlet hiển thị chi tiết thông tin phim, tập phim và các đánh giá
 */
@WebServlet(name = "MovieDetailServlet", urlPatterns = { "/movie-detail" })
public class MovieDetailServlet extends HttpServlet {

    /**
     * Lấy thông tin phim và hiển thị trang chi tiết (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        // Lấy ID phim từ URL
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect("home");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            Connection conn = DBContext.getConnection();
            MovieDAO movieDao = new MovieDAO(conn);
            CategoryDAO catDao = new CategoryDAO(conn);
            ReviewDAO reviewDao = new ReviewDAO(conn);

            // Kiểm tra phim tồn tại
            Movie movie = movieDao.getMovieById(id);
            if (movie == null) {
                response.sendRedirect("home");
                return;
            }
            
            // Tăng lượt xem mỗi khi có người truy cập trang chi tiết
            movieDao.incrementViews(id);

            // Lấy danh sách thể loại và đánh giá
            List<Category> categories = catDao.getAllCategories();
            List<Review> reviews = reviewDao.getReviewsByMovieId(id);
            double avgRating = reviewDao.getAverageRating(id);

            // --- XỬ LÝ DANH SÁCH TẬP PHIM ---
            dal.EpisodeDAO epDao = new dal.EpisodeDAO(conn);
            List<model.Episode> episodes = epDao.getEpisodesByMovieId(id);
            request.setAttribute("episodes", episodes);
            
            // Xác định tập phim sẽ phát (Mặc định là tập 1 hoặc tập được yêu cầu)
            model.Episode currentEpisode = null;
            if (!episodes.isEmpty()) {
                String epIdStr = request.getParameter("episodeId");
                if (epIdStr != null && !epIdStr.isEmpty()) {
                    int epId = Integer.parseInt(epIdStr);
                    currentEpisode = epDao.getEpisodeById(epId);
                } else {
                    currentEpisode = episodes.get(0);
                }
            }
            request.setAttribute("currentEpisode", currentEpisode);

            // Kiểm tra xem phim đã có trong danh sách yêu thích của người dùng chưa
            boolean isInWatchlist = false;
            model.Account acc = (model.Account) session.getAttribute("account");
            if (acc != null) {
                dao.WatchlistDAO watchlistDao = new dao.WatchlistDAO(conn);
                isInWatchlist = watchlistDao.isInWatchlist(acc.getId(), id);
            }

            // --- KIỂM TRA QUYỀN XEM PHIM TRẢ PHÍ ---
            boolean canWatch = false;
            if (!movie.isFree()) {
                // Phim trả phí: chỉ Admin, VIP, SVIP còn hạn mới được xem
                if (acc != null) {
                    String role = acc.getRole();
                    String status = acc.getAccountStatus();
                    java.sql.Date expDate = acc.getExpirationDate();
                    boolean notExpired = expDate == null || expDate.after(new java.util.Date());
                    boolean isAdmin = role != null && role.equalsIgnoreCase("ADMIN");
                    boolean isVip = status != null && (status.equalsIgnoreCase("VIP") || status.equalsIgnoreCase("SVIP"));
                    canWatch = isAdmin || (isVip && notExpired);
                }
            } else {
                // Phim miễn phí: ai cũng được xem
                canWatch = true;
            }

            // --- ĐẨY DỮ LIỆU SANG JSP ---
            request.setAttribute("movie", movie);
            request.setAttribute("categories", categories);
            request.setAttribute("reviews", reviews);
            request.setAttribute("avgRatingDouble", avgRating);
            request.setAttribute("avgRating", String.format(java.util.Locale.ROOT, "%.1f", avgRating));
            request.setAttribute("isInWatchlist", isInWatchlist);
            request.setAttribute("canWatch", canWatch);

            request.getRequestDispatcher("movie-detail.jsp").forward(request, response);

            if (conn != null) conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }
}
