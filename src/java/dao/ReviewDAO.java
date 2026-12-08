package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Review;

public class ReviewDAO {
    private Connection conn;

    /**
     * Khởi tạo ReviewDAO với kết nối CSDL
     * @param conn Kết nối SQL
     */
    public ReviewDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Thêm một đánh giá mới cho phim
     * @param r Đối tượng Review chứa thông tin đánh giá
     * @throws SQLException Lỗi SQL
     */
    public void addReview(Review r) throws SQLException {
        String sql = "INSERT INTO Review (movieId, accountId, rating, comment) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, r.getMovieId());
        ps.setInt(2, r.getAccountId());
        ps.setInt(3, r.getRating());
        ps.setString(4, r.getComment());
        ps.executeUpdate();
    }

    /**
     * Lấy danh sách đánh giá của một bộ phim theo ID
     * @param movieId ID của phim
     * @return Danh sách các đánh giá (Review) kèm tên người dùng
     */
    public List<Review> getReviewsByMovieId(int movieId) {
        List<Review> list = new ArrayList<>();
        String sql = "SELECT r.*, a.name as accountName FROM Review r JOIN Account a ON r.accountId = a.id WHERE r.movieId = ? ORDER BY r.createdAt DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, movieId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Review(
                        rs.getInt("id"),
                        rs.getInt("movieId"),
                        rs.getInt("accountId"),
                        rs.getString("accountName"),
                        rs.getInt("rating"),
                        rs.getString("comment"),
                        rs.getTimestamp("createdAt")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Tính điểm đánh giá trung bình của một bộ phim
     * @param movieId ID của phim
     * @return Điểm trung bình (double)
     */
    public double getAverageRating(int movieId) {
        String sql = "SELECT AVG(CAST(rating AS FLOAT)) FROM Review WHERE movieId = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, movieId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
