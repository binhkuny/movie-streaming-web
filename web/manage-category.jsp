<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
        <title>Quản lý Thể loại - Admin</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/admin.css">
        <script>
            function showEdit(id) {
                document.getElementById('edit-span-' + id).style.display = 'none';
                document.getElementById('edit-form-' + id).style.display = 'inline-flex';
            }
            function cancelEdit(id) {
                document.getElementById('edit-span-' + id).style.display = 'inline';
                document.getElementById('edit-form-' + id).style.display = 'none';
            }
        </script>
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
                            <i class="fas fa-tags" style="color: #e74c3c; margin-right: 10px;"></i>Quản lý Thể loại
                        </div>
                        <div class="admin-topbar-subtitle">Thêm, sửa, xóa thể loại phim</div>
                    </div>
                    <div class="admin-topbar-actions">
                        <a href="admin" class="admin-btn admin-btn-outline">
                            <i class="fas fa-chart-line"></i> Dashboard
                        </a>
                    </div>
                </div>

                <div class="admin-page-content">

                    <!-- Error/Success Messages -->
                    <c:if test="${not empty error}">
                        <div style="background: rgba(231,76,60,0.1); border: 1px solid rgba(231,76,60,0.3); border-radius: 10px; padding: 14px 20px; margin-bottom: 20px; color: #e74c3c; display: flex; align-items: center; gap: 10px;">
                            <i class="fas fa-exclamation-circle"></i> ${error}
                        </div>
                    </c:if>

                    <!-- Add Category Form -->
                    <div class="admin-card" style="margin-bottom: 24px;">
                        <div class="admin-card-header">
                            <div class="admin-card-title">
                                <div class="card-icon"><i class="fas fa-plus"></i></div>
                                Thêm Thể loại mới
                            </div>
                        </div>
                        <div style="padding: 24px;">
                            <form action="manage-category" method="post" style="display: flex; gap: 12px; align-items: flex-end;">
                                <input type="hidden" name="action" value="add" />
                                <div class="admin-form-group" style="flex: 1; margin: 0;">
                                    <label class="admin-form-label">Tên thể loại</label>
                                    <input type="text" name="name" class="admin-form-control"
                                           placeholder="Ví dụ: Khoa học viễn tưởng" required />
                                </div>
                                <button type="submit" class="admin-btn admin-btn-primary" style="height: 42px;">
                                    <i class="fas fa-plus"></i> Thêm mới
                                </button>
                            </form>
                        </div>
                    </div>

                    <!-- Category List Table -->
                    <div class="admin-card">
                        <div class="admin-card-header">
                            <div class="admin-card-title">
                                <div class="card-icon"><i class="fas fa-list"></i></div>
                                Danh sách Thể loại
                            </div>
                            <span style="font-size: 13px; color: #64748b;">${categories.size()} thể loại</span>
                        </div>
                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th style="width: 70px;">#</th>
                                    <th>Tên Thể loại</th>
                                    <th style="width: 180px; text-align: right; padding-right: 24px;">Hành động</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="cat" items="${categories}" varStatus="status">
                                    <tr>
                                        <td style="color: #64748b;">${status.count}</td>
                                        <td>
                                            <span id="edit-span-${cat.id}" style="color: #e2e8f0;">${cat.name}</span>
                                            <div id="edit-form-${cat.id}" style="display: none;">
                                                <form action="manage-category" method="post" style="display: flex; gap: 8px; align-items: center;">
                                                    <input type="hidden" name="action" value="update" />
                                                    <input type="hidden" name="id" value="${cat.id}" />
                                                    <input type="text" name="name" value="${cat.name}" class="admin-form-control"
                                                           required style="max-width: 220px; padding: 6px 12px;" />
                                                    <button type="submit" class="admin-btn admin-btn-primary" style="padding: 6px 14px; font-size: 12px;">Lưu</button>
                                                    <button type="button" class="admin-btn admin-btn-outline" style="padding: 6px 14px; font-size: 12px;"
                                                            onclick="cancelEdit(${cat.id})">Hủy</button>
                                                </form>
                                            </div>
                                        </td>
                                        <td style="text-align: right; padding-right: 20px;">
                                            <div class="table-actions" style="justify-content: flex-end;">
                                                <button class="btn-icon edit" onclick="showEdit(${cat.id})" title="Sửa">
                                                    <i class="fas fa-edit"></i>
                                                </button>
                                                <a href="manage-category?action=delete&id=${cat.id}" class="btn-icon delete" title="Xóa"
                                                   onclick="return confirm('Bạn có chắc muốn xóa thể loại này?');">
                                                    <i class="fas fa-trash"></i>
                                                </a>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty categories}">
                                    <tr>
                                        <td colspan="3" style="text-align: center; padding: 40px; color: #64748b;">
                                            <i class="fas fa-tags" style="font-size: 32px; display:block; margin-bottom: 10px;"></i>
                                            Chưa có thể loại nào
                                        </td>
                                    </tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>

                </div>
            </main>
        </div>
    </body>
</html>