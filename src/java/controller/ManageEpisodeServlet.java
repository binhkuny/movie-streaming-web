package controller;

import dal.DBContext;
import dal.EpisodeDAO;
import dal.MovieDAO;
import model.Account;
import model.Episode;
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
import java.util.List;
import java.util.UUID;

/**
 * Servlet quản lý các tập phim (Dành cho phim bộ) - Admin
 */
@WebServlet(name = "ManageEpisodeServlet", urlPatterns = { "/manage-episode" })
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,
    maxFileSize = 1024L * 1024 * 1024 * 2,
    maxRequestSize = 1024L * 1024 * 1024 * 2
)
public class ManageEpisodeServlet extends HttpServlet {

    /**
     * Hiển thị danh sách các tập của một bộ phim (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Bảo mật
        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // Lấy ID phim để truy vấn các tập liên quan
            int movieId = Integer.parseInt(request.getParameter("movieId"));
            Connection conn = DBContext.getConnection();
            MovieDAO movieDAO = new MovieDAO(conn);
            EpisodeDAO episodeDAO = new EpisodeDAO(conn);

            Movie movie = movieDAO.getMovieById(movieId);
            List<Episode> episodes = episodeDAO.getEpisodesByMovieId(movieId);

            request.setAttribute("movie", movie);
            request.setAttribute("episodes", episodes);
            request.getRequestDispatcher("manage-episode.jsp").forward(request, response);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }

    /**
     * Xử lý thêm mới hoặc xóa tập phim (POST)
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

        String action = request.getParameter("action");
        int movieId = Integer.parseInt(request.getParameter("movieId"));

        try {
            Connection conn = DBContext.getConnection();
            EpisodeDAO dao = new EpisodeDAO(conn);

            if ("add".equalsIgnoreCase(action)) {
                // Thêm một tập phim mới
                int epNum = Integer.parseInt(request.getParameter("episodeNumber"));
                String epName = request.getParameter("name");
                String videoLink = request.getParameter("videoLink");

                dao.addEpisode(new Episode(0, movieId, epNum, epName, videoLink));
            } else if ("delete".equalsIgnoreCase(action)) {
                // Xóa tập phim theo ID
                int id = Integer.parseInt(request.getParameter("id"));
                dao.deleteEpisode(id);
            }

            conn.close();
            response.sendRedirect("manage-episode?movieId=" + movieId);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("manage-episode?movieId=" + movieId + "&error=1");
        }
    }
}
