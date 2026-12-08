package dal;

import model.Episode;
import java.sql.*;
import java.util.*;

public class EpisodeDAO {
    private Connection conn;

    /**
     * Khởi tạo EpisodeDAO với kết nối CSDL
     * @param conn Kết nối SQL
     */
    public EpisodeDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Lấy danh sách các tập phim theo ID của bộ phim
     * @param movieId ID của phim
     * @return Danh sách các tập phim (Episode) sắp xếp theo số tập
     */
    public List<Episode> getEpisodesByMovieId(int movieId) {
        List<Episode> list = new ArrayList<>();
        String sql = "SELECT * FROM Episode WHERE movieId = ? ORDER BY episodeNumber ASC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, movieId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Episode(
                    rs.getInt("id"),
                    rs.getInt("movieId"),
                    rs.getInt("episodeNumber"),
                    rs.getString("name"),
                    rs.getString("videoLink")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm một tập phim mới vào hệ thống
     * @param e Đối tượng Episode chứa thông tin tập phim
     * @throws SQLException Lỗi SQL
     */
    public void addEpisode(Episode e) throws SQLException {
        String sql = "INSERT INTO Episode (movieId, episodeNumber, name, videoLink) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, e.getMovieId());
        ps.setInt(2, e.getEpisodeNumber());
        ps.setString(3, e.getName());
        ps.setString(4, e.getVideoLink());
        ps.executeUpdate();
    }

    /**
     * Xóa một tập phim khỏi hệ thống theo ID
     * @param id ID của tập phim cần xóa
     * @throws SQLException Lỗi SQL
     */
    public void deleteEpisode(int id) throws SQLException {
        String sql = "DELETE FROM Episode WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    /**
     * Lấy thông tin chi tiết của một tập phim theo ID
     * @param id ID tập phim
     * @return Đối tượng Episode hoặc null nếu không tìm thấy
     */
    public Episode getEpisodeById(int id) {
        String sql = "SELECT * FROM Episode WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Episode(
                    rs.getInt("id"),
                    rs.getInt("movieId"),
                    rs.getInt("episodeNumber"),
                    rs.getString("name"),
                    rs.getString("videoLink")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
