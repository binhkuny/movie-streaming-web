package controller;

import dal.DBContext;
import dao.ReviewDAO;
import model.Account;
import model.Review;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;

/**
 * Servlet xử lý việc thêm đánh giá (Bình luận & Điểm số) cho phim
 */
@WebServlet(name = "AddReviewServlet", urlPatterns = { "/add-review" })
public class AddReviewServlet extends HttpServlet {

    /**
     * Nhận dữ liệu đánh giá từ người dùng và lưu vào CSDL (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Yêu cầu đăng nhập mới được bình luận
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // Lấy các tham số từ form đánh giá
            int movieId = Integer.parseInt(request.getParameter("movieId"));
            int rating = Integer.parseInt(request.getParameter("rating"));
            String comment = request.getParameter("comment");

            // Tạo mới đối tượng Review
            Review r = new Review();
            r.setMovieId(movieId);
            r.setAccountId(acc.getId());
            r.setRating(rating);
            r.setComment(comment);

            Connection conn = DBContext.getConnection();
            ReviewDAO dao = new ReviewDAO(conn);
            // Lưu vào CSDL qua DAO
            dao.addReview(r);

            if (conn != null) conn.close();

            // Quay về trang chi tiết phim sau khi bình luận xong
            response.sendRedirect("movie-detail?id=" + movieId);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }
}
