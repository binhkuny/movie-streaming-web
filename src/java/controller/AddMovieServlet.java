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

import dao.CategoryDAO;
import model.Category;
import java.util.List;

/**
 * Servlet xử lý việc thêm phim mới vào hệ thống (Chỉ dành cho Admin)
 */
@WebServlet(name = "AddMovieServlet", urlPatterns = { "/add-movie" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2 MB
        maxFileSize = 1024L * 1024 * 1024 * 2, // 2 GB
        maxRequestSize = 1024L * 1024 * 1024 * 2 // 2 GB
)
public class AddMovieServlet extends HttpServlet {

    /**
     * Hiển thị trang form thêm phim mới (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Kiểm tra quyền Admin
        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            Connection conn = DBContext.getConnection();
            CategoryDAO catDao = new CategoryDAO(conn);
            // Lấy danh sách thể loại để admin chọn từ dropdown
            List<Category> categories = catDao.getAllCategories();
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("add-movie.jsp").forward(request, response);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }

    /**
     * Xử lý nhận dữ liệu phim và upload file (POST)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // Lấy các thông tin văn bản từ form
            String name = request.getParameter("name");
            String image = request.getParameter("image");
            String description = request.getParameter("description");
            String publishedDateStr = request.getParameter("publishedDate");
            boolean isFree = request.getParameter("isFree") != null;
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            String movieLink = request.getParameter("movieLink");
            String trailerLink = request.getParameter("trailerLink");
            String status = request.getParameter("status");
            String director = request.getParameter("director");
            String duration = request.getParameter("duration");
            String language = request.getParameter("language");
            String origin = request.getParameter("origin");
            String actors = request.getParameter("actors");

            // --- XỬ LÝ UPLOAD ẢNH BÌA ---
            Part imagePart = request.getPart("imageFile");
            if (imagePart != null && imagePart.getSize() > 0) {
                // Tạo tên file duy nhất sử dụng UUID
                String imgFileName = Paths.get(imagePart.getSubmittedFileName()).getFileName().toString();
                String uniqueImgName = UUID.randomUUID().toString() + "_" + imgFileName;

                // Đường dẫn thư mục lưu ảnh
                String imgUploadPath = request.getServletContext().getRealPath("") + File.separator + "uploads"
                        + File.separator + "images";
                File imgUploadDir = new File(imgUploadPath);
                if (!imgUploadDir.exists()) {
                    imgUploadDir.mkdirs();
                }

                // Ghi file xuống ổ đĩa
                String imgFilePath = imgUploadPath + File.separator + uniqueImgName;
                imagePart.write(imgFilePath);

                // Đường dẫn URL để lưu vào CSDL
                image = "uploads/images/" + uniqueImgName;
            }

            // --- XỬ LÝ UPLOAD TRAILER ---
            Part trailerPart = request.getPart("trailerFile");
            if (trailerPart != null && trailerPart.getSize() > 0) {
                String fileName = Paths.get(trailerPart.getSubmittedFileName()).getFileName().toString();
                String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;

                String uploadPath = request.getServletContext().getRealPath("") + File.separator + "uploads"
                        + File.separator + "trailers";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                String filePath = uploadPath + File.separator + uniqueFileName;
                trailerPart.write(filePath);

                trailerLink = "uploads/trailers/" + uniqueFileName;
            }

            // Lấy loại phim (1: Lẻ, 2: Bộ)
            int type = 1;
            try {
                type = Integer.parseInt(request.getParameter("type"));
            } catch (Exception ignored) {
            }

            // Định dạng ngày tháng
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date publishedDate = sdf.parse(publishedDateStr);

            // Tạo đối tượng Movie mới
            Movie m = new Movie(0, name, image, description, publishedDate, isFree, categoryId, movieLink, type,
                    trailerLink, status, director, duration, language, origin, actors, 0);

            // Lưu vào CSDL và lấy ID phim vừa tạo
            Connection conn = DBContext.getConnection();
            MovieDAO dao = new MovieDAO(conn);
            int movieId = dao.addMovie(m);

            session.setAttribute("message", "Thêm phim thành công!");
            // Sau khi thêm phim, chuyển đến trang quản lý tập phim để thêm tập (nếu là phim bộ)
            response.sendRedirect("manage-episode?movieId=" + movieId);
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Lỗi thêm phim: " + e.getMessage());
            response.sendRedirect("home");
        }
    }
}
