<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account" %>
<%
    Account sidebarAcc = (Account) session.getAttribute("account");
    String currentUrl = request.getRequestURI();
    String p = request.getContextPath();
    String viewParam = request.getParameter("view");
    boolean isLoginHistory = viewParam != null && viewParam.equals("login-history");
    boolean isAccounts = viewParam != null && viewParam.equals("accounts");
    boolean isOrders = viewParam != null && viewParam.equals("orders");
    boolean isManageCategory = currentUrl.contains("manage-category");
    boolean isAddMovie = currentUrl.contains("add-movie");
    boolean isAdmin = currentUrl.endsWith("/admin") && viewParam == null;
%>
<!-- Admin Sidebar -->
<aside class="admin-sidebar">
    <!-- Logo -->
    <div class="admin-sidebar-logo">
        <div class="logo-icon">🎬</div>
        <div>
            <div class="logo-text">MOVIEPLAY</div>
            <div class="logo-sub">Admin Panel</div>
        </div>
    </div>

    <!-- Navigation -->
    <nav class="admin-nav">
        <div class="admin-nav-section">
            <div class="admin-nav-label">Tổng quan</div>
            <a href="<%= p %>/admin" class="admin-nav-item <%= isAdmin ? "active" : "" %>">
                <span class="nav-icon"><i class="fas fa-chart-line"></i></span>
                Dashboard
            </a>
        </div>

        <div class="admin-nav-section">
            <div class="admin-nav-label">Quản lý Phim</div>
            <a href="<%= p %>/home" class="admin-nav-item">
                <span class="nav-icon"><i class="fas fa-film"></i></span>
                Danh sách Phim
            </a>
            <a href="<%= p %>/add-movie" class="admin-nav-item <%= isAddMovie ? "active" : "" %>">
                <span class="nav-icon"><i class="fas fa-plus-circle"></i></span>
                Thêm Phim mới
            </a>
            <a href="<%= p %>/manage-category" class="admin-nav-item <%= isManageCategory ? "active" : "" %>">
                <span class="nav-icon"><i class="fas fa-tags"></i></span>
                Thể loại
            </a>
        </div>

        <div class="admin-nav-section">
            <div class="admin-nav-label">Người dùng</div>
            <a href="<%= p %>/admin?view=accounts" class="admin-nav-item <%= isAccounts ? "active" : "" %>">
                <span class="nav-icon"><i class="fas fa-users-cog"></i></span>
                Quản lý Tài khoản
            </a>
            <a href="<%= p %>/admin?view=login-history" class="admin-nav-item <%= isLoginHistory ? "active" : "" %>">
                <span class="nav-icon"><i class="fas fa-history"></i></span>
                Lịch sử Đăng nhập
            </a>
            <a href="<%= p %>/admin?view=orders" class="admin-nav-item <%= isOrders ? "active" : "" %>">
                <span class="nav-icon"><i class="fas fa-file-invoice-dollar"></i></span>
                Lịch sử Giao dịch
            </a>
        </div>

        <div class="admin-nav-section">
            <div class="admin-nav-label">Hệ thống</div>
            <a href="<%= p %>/home" class="admin-nav-item">
                <span class="nav-icon"><i class="fas fa-home"></i></span>
                Trang chủ
            </a>
            <a href="<%= p %>/logout" class="admin-nav-item" style="color: #e74c3c;">
                <span class="nav-icon"><i class="fas fa-sign-out-alt"></i></span>
                Đăng xuất
            </a>
        </div>
    </nav>

    <!-- User Info -->
    <div class="admin-sidebar-footer">
        <div class="admin-user-info">
            <div class="admin-user-avatar">
                <%= sidebarAcc != null ? sidebarAcc.getName().substring(0,1).toUpperCase() : "A" %>
            </div>
            <div>
                <div class="admin-user-name"><%= sidebarAcc != null ? sidebarAcc.getName() : "Admin" %></div>
                <div class="admin-user-role">ADMIN</div>
            </div>
        </div>
    </div>
</aside>
