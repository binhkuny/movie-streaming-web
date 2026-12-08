<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%
    Account acc = (Account) session.getAttribute("account");
    if (acc == null || !acc.getRole().equalsIgnoreCase("ADMIN")) {
        response.sendRedirect("home");
        return;
    }
%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Quản lý tập phim - MoviePlay Admin</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/admin.css">
    </head>
    <body class="admin-body">
        <div class="admin-layout">

            <!-- Sidebar -->
            <jsp:include page="includes/admin-sidebar.jsp" />

            <!-- Main Content -->
            <main class="admin-main">

                <!-- Top Bar -->
                <div class="admin-topbar">
                    <div>
                        <div class="admin-topbar-title">
                            <i class="fas fa-list-ol" style="color: #e74c3c; margin-right: 10px;"></i>Quản lý tập phim
                        </div>
                        <div class="admin-topbar-subtitle">Phim: <span style="color: #fff; font-weight: 600;">${movie.name}</span></div>
                    </div>
                    <div class="admin-topbar-actions">
                        <a href="home" class="admin-btn admin-btn-outline">
                            <i class="fas fa-arrow-left"></i> Quay lại Home
                        </a>
                    </div>
                </div>

                <div class="admin-page-content">

                    <!-- Thông báo -->
                    <c:if test="${not empty sessionScope.message}">
                        <div style="background: rgba(46,204,113,0.1); border: 1px solid rgba(46,204,113,0.3); border-radius: 10px; padding: 14px 20px; margin-bottom: 20px; color: #2ecc71; display: flex; align-items: center; gap: 10px;">
                            <i class="fas fa-check-circle"></i> ${sessionScope.message}
                            <% session.removeAttribute("message"); %>
                        </div>
                    </c:if>
                    <c:if test="${not empty sessionScope.error}">
                        <div style="background: rgba(231,76,60,0.1); border: 1px solid rgba(231,76,60,0.3); border-radius: 10px; padding: 14px 20px; margin-bottom: 20px; color: #e74c3c; display: flex; align-items: center; gap: 10px;">
                            <i class="fas fa-exclamation-circle"></i> ${sessionScope.error}
                            <% session.removeAttribute("error"); %>
                        </div>
                    </c:if>

                    <div style="display: grid; grid-template-columns: 350px 1fr; gap: 24px; align-items: start;">

                        <!-- Form thêm tập -->
                        <div class="admin-card">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-plus"></i></div>
                                    Thêm tập mới
                                </div>
                            </div>
                            <div style="padding: 24px;">
                                <form action="manage-episode" method="post" enctype="multipart/form-data" class="admin-form">
                                    <input type="hidden" name="movieId" value="${movie.id}">
                                    <input type="hidden" name="action" value="add">

                                    <div class="admin-form-group">
                                        <label class="admin-form-label">Tập số</label>
                                        <input type="number" name="episodeNumber" class="admin-form-control" value="${episodes.size() + 1}" required>
                                    </div>

                                    <div class="admin-form-group">
                                        <label class="admin-form-label">Tên tập (Tùy chọn)</label>
                                        <input type="text" name="name" class="admin-form-control" placeholder="Ví dụ: Tập mở đầu">
                                    </div>

                                    <div class="admin-form-group">
                                        <label class="admin-form-label">Link phim</label>
                                        <input type="text" name="videoLink" class="admin-form-control" placeholder="Link YouTube/Embed" required>
                                        <div style="margin-top: 6px; font-size: 11px; color: var(--admin-muted);">
                                            Nhập link video từ server hoặc YouTube.
                                        </div>
                                    </div>

                                    <button type="submit" class="admin-btn admin-btn-primary" style="width: 100%; justify-content: center; margin-top: 10px;">
                                        <i class="fas fa-plus"></i> Thêm tập phim
                                    </button>
                                </form>
                            </div>
                        </div>

                        <!-- Danh sách tập -->
                        <div class="admin-card">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-list"></i></div>
                                    Danh sách tập (${episodes.size()})
                                </div>
                            </div>
                            <table class="admin-table">
                                <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Số tập</th>
                                        <th>Tên tập</th>
                                        <th>Đường dẫn video</th>
                                        <th style="text-align: center;">Hành động</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="e" items="${episodes}" varStatus="s">
                                        <tr>
                                            <td style="color: var(--admin-muted); font-size: 12px;">${s.count}</td>
                                            <td><span style="font-weight: 600; color: #fff;">TẬP ${e.episodeNumber}</span></td>
                                            <td>${empty e.name ? '<span style="color: var(--admin-muted); font-style: italic;">Chưa đặt tên</span>' : e.name}</td>
                                            <td>
                                                <code style="background: rgba(0,0,0,0.3); padding: 4px 8px; border-radius: 4px; font-size: 11px; color: #94a3b8;">
                                                    ${fn:length(e.videoLink) > 50 ? fn:substring(e.videoLink, 0, 50).concat('...') : e.videoLink}
                                                </code>
                                            </td>
                                            <td style="text-align: center;">
                                                <a href="manage-episode?movieId=${movie.id}&action=delete&id=${e.id}" 
                                                   class="admin-btn" style="background: rgba(231,76,60,0.1); color: #e74c3c; padding: 6px 10px; border-radius: 6px;"
                                                   onclick="return confirm('Bạn có chắc muốn xóa tập này?')">
                                                    <i class="fas fa-trash-alt"></i>
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty episodes}">
                                        <tr>
                                            <td colspan="5" style="text-align: center; padding: 60px; color: var(--admin-muted);">
                                                <i class="fas fa-film" style="font-size: 40px; display: block; margin-bottom: 12px; opacity: 0.3;"></i>
                                                Chưa có tập phim nào được tải lên.
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>

                    </div>
                </div>
            </main>
        </div>
    </body>
</html>
