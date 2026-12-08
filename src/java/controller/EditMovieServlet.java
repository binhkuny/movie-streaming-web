package controller;

import dal.DBContext;
import dal.MovieDAO;
import model.Account;
import model.Movie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.UUID;

/**
 * Servlet xử lý việc cập nhật thông tin phim đã tồn tại (Admin)
 */
@WebServlet(name = "EditMovieServlet", urlPatterns = { "/edit-movie" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2 MB
    maxFileSize = 1024L * 1024 * 1024 * 2, // 2 GB
    maxRequestSize = 1024L * 1024 * 1024 * 2 // 2 GB
)
public class EditMovieServlet extends HttpServlet {

    /**
     * Hành động xử lý cập nhật dữ liệu (POST)
     * @param request
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Kiểm tra quyền Admin
        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // Lấy dữ liệu ID phim và các trường thông tin
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String image = request.getParameter("image"); // Giữ lại ảnh cũ nếu không upload mới
            String description = request.getParameter("description");
            String publishedDateStr = request.getParameter("publishedDate");
            boolean isFree = request.getParameter("isFree") != null;
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            String movieLink = request.getParameter("movieLink");
            String trailerLink = request.getParameter("trailerLink"); // Giữ trailer cũ nếu không upload mới
            String status = request.getParameter("status");
            String director = request.getParameter("director");
            String duration = request.getParameter("duration");
            String language = request.getParameter("language");
            String origin = request.getParameter("origin");
            String actors = request.getParameter("actors");
            
            // Xử lý upload ảnh bìa mới (nếu có)
            Part imagePart = request.getPart("imageFile");
            if (imagePart != null && imagePart.getSize() > 0) {
                String imgFileName = Paths.get(imagePart.getSubmittedFileName()).getFileName().toString();
                String uniqueImgName = UUID.randomUUID().toString() + "_" + imgFileName;
                
                String imgUploadPath = request.getServletContext().getRealPath("") + File.separator + "uploads" + File.separator + "images";
                File imgUploadDir = new File(imgUploadPath);
                if (!imgUploadDir.exists()) {
                    imgUploadDir.mkdirs();
                }
                
                String imgFilePath = imgUploadPath + File.separator + uniqueImgName;
                imagePart.write(imgFilePath);
                
                image = "uploads/images/" + uniqueImgName;
            }
            
            // Xử lý upload Trailer mới (nếu có)
            Part trailerPart = request.getPart("trailerFile");
            if (trailerPart != null && trailerPart.getSize() > 0) {
                String fileName = Paths.get(trailerPart.getSubmittedFileName()).getFileName().toString();
                String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;
                
                String uploadPath = request.getServletContext().getRealPath("") + File.separator + "uploads" + File.separator + "trailers";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }
                
                String filePath = uploadPath + File.separator + uniqueFileName;
                trailerPart.write(filePath);
                
                trailerLink = "uploads/trailers/" + uniqueFileName;
            }

            int type = 1;
            int views = 0;
            try {
                type = Integer.parseInt(request.getParameter("type"));
                views = Integer.parseInt(request.getParameter("views"));
            } catch (NumberFormatException ignored) {
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date publishedDate = sdf.parse(publishedDateStr);

            Connection conn = DBContext.getConnection();
            MovieDAO dao = new MovieDAO(conn);
            // Tạo đối tượng Movie với thông tin cập nhật
            Movie m = new Movie(id, name, image, description, publishedDate, isFree, categoryId, movieLink,
                    type, trailerLink, status, director, duration, language, origin, actors, views);

            // Gọi phương thức DAO để thực thi câu lệnh UPDATE
            dao.updateMovie(m);
            conn.close();

            response.sendRedirect("home");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home?error=editFailed");
        }
    }
}
