package controller;

import dal.DBContext;
import dal.MovieDAO;
import model.Movie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;

/**
 * Servlet cung cấp các gợi ý tìm kiếm phim dưới dạng JSON (Autocomplete)
 */
@WebServlet(name = "SearchSuggestionServlet", urlPatterns = { "/search-suggestion" })
public class SearchSuggestionServlet extends HttpServlet {

    /**
     * Lấy danh sách phim phù hợp với từ khóa và trả về JSON (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Thiết lập định dạng trả về là JSON
        response.setContentType("application/json;charset=UTF-8");
        String query = request.getParameter("query");

        // Nếu từ khóa trống, trả về mảng rỗng
        if (query == null || query.trim().isEmpty()) {
            response.getWriter().write("[]");
            return;
        }

        Connection conn = DBContext.getConnection();
        MovieDAO dao = new MovieDAO(conn);
        // Tìm kiếm các phim có tiêu đề tương tự từ khóa
        List<Movie> suggestions = dao.getSuggestions(query.trim());

        // Xây dựng chuỗi JSON thủ công để tránh phụ thuộc vào thư viện bên ngoài
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < suggestions.size(); i++) {
            Movie m = suggestions.get(i);
            json.append("{");
            json.append("\"id\":").append(m.getId()).append(",");
            json.append("\"name\":\"").append(m.getName().replace("\"", "\\\"")).append("\",");
            json.append("\"image\":\"").append(m.getImage() != null ? m.getImage().replace("\"", "\\\"") : "")
                    .append("\"");
            json.append("}");
            if (i < suggestions.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");

        try (PrintWriter out = response.getWriter()) {
            out.print(json.toString());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {}
        }
    }
}
