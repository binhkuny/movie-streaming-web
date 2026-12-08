package dao;

import java.sql.*;
import java.util.*;
import model.Category;

public class CategoryDAO {
    private Connection conn;

    /**
     * Khởi tạo CategoryDAO với kết nối CSDL
     * @param conn Kết nối SQL
     */
    public CategoryDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Lấy danh sách tất cả các thể loại phim
     * @return Danh sách các đối tượng Category
     */
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM Category";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm một thể loại mới vào hệ thống
     * @param name Tên thể loại
     */
    public void addCategory(String name) {
        String sql = "INSERT INTO Category(name) VALUES(?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật tên của một thể loại hiện có
     * @param id ID của thể loại
     * @param name Tên mới cần cập nhật
     */
    public void updateCategory(int id, String name) {
        String sql = "UPDATE Category SET name=? WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa một thể loại khỏi hệ thống theo ID
     * @param id ID thể loại cần xóa
     */
    public void deleteCategory(int id) {
        String sql = "DELETE FROM Category WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Kiểm tra xem một thể loại có chứa phim nào không
     * Thường dùng để ngăn việc xóa một thể loại đang được sử dụng
     * @param categoryId ID thể loại
     * @return true nếu có phim, false nếu trống
     */
    public boolean hasMovies(int categoryId) {
        String sql = "SELECT COUNT(*) FROM Movie WHERE categoryId = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đếm tổng số lượng thể loại có trong hệ thống
     * @return Tổng số thể loại
     */
    public int countCategories() {
        String sql = "SELECT COUNT(*) FROM Category";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
