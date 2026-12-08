/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import model.Movie;
import java.sql.*;
import java.util.*;

public class MovieDAO {
    private Connection conn;

    /**
     * Khởi tạo MovieDAO với kết nối CSDL
     * @param conn Kết nối SQL
     */
    public MovieDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Lấy toàn bộ danh sách phim trong hệ thống
     * @return Danh sách các bộ phim (Movie)
     */
    public List<Movie> getAllMovies() {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM Movie";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm một bộ phim mới vào CSDL
     * @param m Đối tượng Movie chứa thông tin phim
     * @return ID của phim vừa được thêm, hoặc -1 nếu thất bại
     * @throws SQLException Lỗi SQL
     */
    public int addMovie(Movie m) throws SQLException {
        String sql = "INSERT INTO Movie (name, image, description, publishedDate, isFree, categoryId, movieLink, type, trailerLink, status, director, duration, language, origin, actors) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, m.getName());
        ps.setString(2, m.getImage());
        ps.setString(3, m.getDescription());
        ps.setDate(4, new java.sql.Date(m.getPublishedDate().getTime()));
        ps.setBoolean(5, m.isFree());
        ps.setInt(6, m.getCategoryId());
        ps.setString(7, m.getMovieLink());
        ps.setInt(8, m.getType());
        ps.setString(9, m.getTrailerLink());
        ps.setString(10, m.getStatus());
        ps.setString(11, m.getDirector());
        ps.setString(12, m.getDuration());
        ps.setString(13, m.getLanguage());
        ps.setString(14, m.getOrigin());
        ps.setString(15, m.getActors());
        ps.executeUpdate();
        
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            return rs.getInt(1);
        }
        return -1;
    }

    /**
     * Đếm tổng số lượng phim có trong hệ thống
     * @return Tổng số phim
     */
    public int countMovies() {
        String sql = "SELECT COUNT(*) FROM Movie";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Cập nhật thông tin chi tiết của một bộ phim
     * @param m Đối tượng Movie đã được chỉnh sửa
     */
    public void updateMovie(Movie m) {
        String sql = "UPDATE Movie SET name=?, image=?, description=?, publishedDate=?, isFree=?, categoryId=?, movieLink=?, type=?, trailerLink=?, status=?, director=?, duration=?, language=?, origin=?, actors=?, views=? WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, m.getName());
            ps.setString(2, m.getImage());
            ps.setString(3, m.getDescription());
            ps.setDate(4, new java.sql.Date(m.getPublishedDate().getTime()));
            ps.setBoolean(5, m.isFree());
            ps.setInt(6, m.getCategoryId());
            ps.setString(7, m.getMovieLink());
            ps.setInt(8, m.getType());
            ps.setString(9, m.getTrailerLink());
            ps.setString(10, m.getStatus());
            ps.setString(11, m.getDirector());
            ps.setString(12, m.getDuration());
            ps.setString(13, m.getLanguage());
            ps.setString(14, m.getOrigin());
            ps.setString(15, m.getActors());
            ps.setInt(16, m.getViews());
            ps.setInt(17, m.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa một bộ phim khỏi hệ thống theo ID
     * @param id ID của phim cần xóa
     */
    public void deleteMovie(int id) {
        String sql = "DELETE FROM Movie WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Lấy thông tin chi tiết của một bộ phim theo ID
     * @param id ID của phim
     * @return Đối tượng Movie hoặc null nếu không tìm thấy
     */
    public Movie getMovieById(int id) {
        String sql = "SELECT * FROM Movie WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Movie(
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
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Tìm kiếm phim theo tên (sử dụng từ khóa)
     * @param keyword Từ khóa tìm kiếm
     * @return Danh sách các phim phù hợp
     */
    public List<Movie> searchMovies(String keyword) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM Movie WHERE name LIKE ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách phim thuộc một thể loại nhất định
     * @param categoryId ID của thể loại
     * @return Danh sách các phim trong thể loại đó
     */
    public List<Movie> getMoviesByCategoryId(int categoryId) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM Movie WHERE categoryId = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách phim dựa trên phân loại (Phim lẻ/Phim bộ)
     * @param type Loại phim (1: Phim lẻ, 2: Phim bộ)
     * @return Danh sách phim tương ứng
     */
    public List<Movie> getMoviesByType(int type) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM Movie WHERE type = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, type);
            ResultSet rs = ps.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách gợi ý phim khi người dùng gõ tìm kiếm (tối đa 10 gợi ý)
     * @param query Chuỗi tìm kiếm hiện tại
     * @return Danh sách rút gọn các bộ phim gợi ý
     */
    public List<Movie> getSuggestions(String query) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT TOP 10 id, name, image FROM Movie WHERE name LIKE ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + query + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Movie m = new Movie(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("image"),
                        null, null, false, 0, null, 0, null,
                        null, null, null, null, null, null, 0);
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Đếm số lượng phim dựa trên các bộ lọc (Tìm kiếm, Thể loại, Loại phim, Quốc gia, Năm)
     * @param keyword Từ khóa (nếu có)
     * @param categoryId ID thể loại (nếu có)
     * @param type Loại phim (nếu có)
     * @param origin Quốc gia sản xuất (nếu có)
     * @param year Năm phát hành (nếu có)
     * @return Số lượng phim thỏa mãn điều kiện
     */
    public int countMovies(String keyword, Integer categoryId, Integer type, String origin, Integer year, Boolean isFree) {
        int count = 0;
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM Movie WHERE 1=1 ");
        if (keyword != null && !keyword.isEmpty())
            sql.append(" AND name LIKE ? ");
        if (categoryId != null)
            sql.append(" AND categoryId = ? ");
        if (type != null)
            sql.append(" AND type = ? ");
        if (origin != null && !origin.isEmpty())
            sql.append(" AND origin LIKE ? ");
        if (year != null)
            sql.append(" AND YEAR(publishedDate) = ? ");
        if (isFree != null)
            sql.append(" AND isFree = ? ");

        try {
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            int index = 1;
            if (keyword != null && !keyword.isEmpty())
                ps.setString(index++, "%" + keyword + "%");
            if (categoryId != null)
                ps.setInt(index++, categoryId);
            if (type != null)
                ps.setInt(index++, type);
            if (origin != null && !origin.isEmpty())
                ps.setString(index++, "%" + origin + "%");
            if (year != null)
                ps.setInt(index++, year);
            if (isFree != null)
                ps.setBoolean(index++, isFree);

            ResultSet rs = ps.executeQuery();
            if (rs.next())
                count = rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    /**
     * Lấy danh sách phim phân trang kèm theo các bộ lọc
     * @param page Trang hiện tại
     * @param pageSize Số lượng phim mỗi trang
     * @param keyword Từ khóa tìm kiếm
     * @param categoryId ID thể loại
     * @param type Loại phim
     * @param origin Quốc gia sản xuất
     * @param year Năm phát hành
     * @return Danh sách phim cho trang yêu cầu
     */
    public List<Movie> getMoviesPaginated(int page, int pageSize, String keyword, Integer categoryId, Integer type, String origin, Integer year, Boolean isFree) {
        List<Movie> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM Movie WHERE 1=1 ");
        if (keyword != null && !keyword.isEmpty())
            sql.append(" AND name LIKE ? ");
        if (categoryId != null)
            sql.append(" AND categoryId = ? ");
        if (type != null)
            sql.append(" AND type = ? ");
        if (origin != null && !origin.isEmpty())
            sql.append(" AND origin LIKE ? ");
        if (year != null)
            sql.append(" AND YEAR(publishedDate) = ? ");
        if (isFree != null)
            sql.append(" AND isFree = ? ");
        sql.append(" ORDER BY id OFFSET ? ROWS FETCH NEXT ? ROWS ONLY ");

        try {
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            int index = 1;
            if (keyword != null && !keyword.isEmpty())
                ps.setString(index++, "%" + keyword + "%");
            if (categoryId != null)
                ps.setInt(index++, categoryId);
            if (type != null)
                ps.setInt(index++, type);
            if (origin != null && !origin.isEmpty())
                ps.setString(index++, "%" + origin + "%");
            if (year != null)
                ps.setInt(index++, year);
            if (isFree != null)
                ps.setBoolean(index++, isFree);
            ps.setInt(index++, (page - 1) * pageSize);
            ps.setInt(index++, pageSize);

            ResultSet rs = ps.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách phim đang thịnh hành (dựa trên lượt xem cao nhất)
     * @param limit Số lượng phim tối đa cần lấy
     * @return Danh sách phim thịnh hành
     */
    public List<Movie> getTrendingMovies(int limit) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT TOP (?) * FROM Movie ORDER BY views DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Movie(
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
                        rs.getInt("views")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách phim theo trạng thái đặc biệt (Ví dụ: "Hot", "New", "Phim Bộ")
     * @param status Trạng thái cần lọc
     * @param limit Số lượng phim tối đa
     * @return Danh sách phim phù hợp
     */
    public List<Movie> getMoviesBySpecialStatus(String status, int limit) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT TOP (?) * FROM Movie WHERE status LIKE ? ORDER BY publishedDate DESC";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            ps.setString(2, "%" + status + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Movie(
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
                        rs.getInt("views")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Tăng số lượt xem của một bộ phim khi có người truy cập
     * @param movieId ID của phim
     */
    public void incrementViews(int movieId) {
        String sql = "UPDATE Movie SET views = views + 1 WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, movieId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
