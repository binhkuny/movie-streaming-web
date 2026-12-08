package controller;

import dal.DBContext;
import dao.AccountDAO;
import dal.MovieDAO;
import dao.CategoryDAO;
import model.Account;
import model.LoginHistory;
import model.Order;
import dao.OrderDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.util.List; 

/**
 * Servlet quản lý bảng điều khiển (Dashboard) dành cho Quản trị viên
 */
@WebServlet(name = "AdminDashboardServlet", urlPatterns = {"/admin"})
public class AdminDashboardServlet extends HttpServlet {

    /**
     * Hiển thị giao diện Dashboard và các thống kê cơ bản (GET)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("account");

        // Kiểm tra quyền truy cập: Chỉ dành cho tài khoản Admin
        if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            Connection conn = DBContext.getConnection();
            AccountDAO accountDAO = new AccountDAO(conn);
            MovieDAO movieDAO = new MovieDAO(conn);
            CategoryDAO categoryDAO = new CategoryDAO(conn);

            // Thu thập các thông số thống kê để hiển thị
            int totalMovies = movieDAO.countMovies();
            int totalAccounts = accountDAO.countAccounts();
            int totalCategories = categoryDAO.countCategories();

            // Lấy toàn bộ lịch sử đăng nhập gần đây
            List<LoginHistory> loginHistory = accountDAO.getAllLoginHistory();

            // Truyền dữ liệu sang View (JSP)
            request.setAttribute("totalMovies", totalMovies);
            request.setAttribute("totalAccounts", totalAccounts);
            request.setAttribute("totalCategories", totalCategories);
            request.setAttribute("loginHistory", loginHistory);
            request.setAttribute("pageTitle", "Bảng điều khiển Admin");

            // Xử lý các chế độ xem bổ sung (Lịch sử/Quản lý tài khoản)
            String view = request.getParameter("view");
            if ("login-history".equals(view)) {
                request.setAttribute("currentView", "login-history");
            } else if ("accounts".equals(view)) {
                List<Account> accounts = accountDAO.getAllAccounts();
                request.setAttribute("accounts", accounts);
                request.setAttribute("currentView", "accounts");
            } else if ("orders".equals(view)) {
                OrderDAO orderDAO = new OrderDAO(conn);
                List<Order> orders = orderDAO.getAllOrders();
                request.setAttribute("orders", orders);
                request.setAttribute("currentView", "orders");
            }

            // Chuyển hướng sang trang giao diện Admin
            request.getRequestDispatcher("admin-dashboard.jsp").forward(request, response);
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }

    /**
     * Xử lý các hành động quản trị viên gửi lên (POST) - Ví dụ: Xóa tài khoản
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

        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            // Xử lý xóa tài khoản người dùng
            int id = Integer.parseInt(request.getParameter("id"));

            // Ràng buộc bảo mật: Không cho phép Admin tự xóa tài khoản của chính mình
            if (id == acc.getId()) {
                response.sendRedirect("admin?view=accounts&error=selfdelete");
                return;
            }

            try (Connection conn = DBContext.getConnection()) {
                AccountDAO accountDAO = new AccountDAO(conn);
                boolean success = accountDAO.deleteAccount(id);
                if (success) {
                    response.sendRedirect("admin?view=accounts&success=deleted");
                } else {
                    response.sendRedirect("admin?view=accounts&error=failed");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("admin?view=accounts&error=exception");
            }
        } else if ("delete_order".equals(action)) {
            int orderId = Integer.parseInt(request.getParameter("id"));
            try (Connection conn = DBContext.getConnection()) {
                OrderDAO orderDAO = new OrderDAO(conn);
                boolean success = orderDAO.deleteOrder(orderId);
                if (success) {
                    response.sendRedirect("admin?view=orders&success=deleted_order");
                } else {
                    response.sendRedirect("admin?view=orders&error=failed_order");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("admin?view=orders&error=exception");
            }
        } else if ("delete_login_history".equals(action)) {
            int historyId = Integer.parseInt(request.getParameter("id"));
            try (Connection conn = DBContext.getConnection()) {
                AccountDAO accountDAO = new AccountDAO(conn);
                boolean success = accountDAO.deleteLoginHistory(historyId);
                if (success) {
                    response.sendRedirect("admin?view=login-history&success=deleted_history");
                } else {
                    response.sendRedirect("admin?view=login-history&error=failed_history");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("admin?view=login-history&error=exception");
            }
        } else if ("clear_login_history".equals(action)) {
            try (Connection conn = DBContext.getConnection()) {
                AccountDAO accountDAO = new AccountDAO(conn);
                boolean success = accountDAO.clearAllLoginHistory();
                if (success) {
                    response.sendRedirect("admin?view=login-history&success=cleared_history");
                } else {
                    response.sendRedirect("admin?view=login-history&error=failed_clear");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("admin?view=login-history&error=exception");
            }
        }
    }
}
