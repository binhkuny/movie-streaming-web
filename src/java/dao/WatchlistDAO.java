package dao;

import model.Movie;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WatchlistDAO {
    private Connection conn;

    /**
     * Khởi tạo WatchlistDAO với kết nối CSDL
     * @param conn Kết nối SQL
     */
    public WatchlistDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Thêm một bộ phim vào danh sách phim yêu thích (Watchlist)
     * @param accountId ID của tài khoản
     * @param movieId ID của phim
     * @return true nếu thêm thành công
     */
    public boolean addToWatchlist(int accountId, int movieId) {
        String sql = "INSERT INTO Watchlist (account_id, movie_id) VALUES (?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, accountId);
            pst.setInt(2, movieId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Watchlist Add Error: " + e.getMessage());
        }
        return false;
    }

    /**
     * Xóa một bộ phim khỏi danh sách phim yêu thích
     * @param accountId ID của tài khoản
     * @param movieId ID của phim
     * @return true nếu xóa thành công
     */
    public boolean removeFromWatchlist(int accountId, int movieId) {
        String sql = "DELETE FROM Watchlist WHERE account_id = ? AND movie_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, accountId);
            pst.setInt(2, movieId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Watchlist Remove Error: " + e.getMessage());
        }
        return false;
    }

    /**
     * Kiểm tra xem một bộ phim có nằm trong Watchlist của người dùng hay không
     * @param accountId ID tài khoản
     * @param movieId ID phim
     * @return true nếu đã có trong Watchlist
     */
    public boolean isInWatchlist(int accountId, int movieId) {
        String sql = "SELECT 1 FROM Watchlist WHERE account_id = ? AND movie_id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, accountId);
            pst.setInt(2, movieId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Watchlist Check Error: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy danh sách các bộ phim trong Watchlist của một tài khoản
     * @param accountId ID của tài khoản
     * @return Danh sách các đối tượng Movie
     */
    public List<Movie> getWatchlist(int accountId) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT m.* FROM Movie m JOIN Watchlist w ON m.id = w.movie_id WHERE w.account_id = ? ORDER BY w.added_date DESC";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, accountId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Movie m = new Movie(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("image"),
                            rs.getString("description"),
                            rs.getDate("publishedDate"),
                            rs.getBoolean("isFree"),
                            rs.getInt("categoryId"),
                            rs.getString("movieLink"),
                            rs.getInt("type"),
                            rs.getString("trailerLink"),
                            rs.getString("status"),
                            rs.getString("director"),
                            rs.getString("duration"),
                            rs.getString("language"),
                            rs.getString("origin"),
                            rs.getString("actors"),
                            rs.getInt("views"));
                    list.add(m);
                }
            }
        } catch (SQLException e) {
            System.out.println("Get Watchlist Error: " + e.getMessage());
        }
        return list;
    }
}
