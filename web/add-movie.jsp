<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account, model.Category, java.util.List" %>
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
        <title>Thêm Phim Mới - Admin</title>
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
                            <i class="fas fa-plus-circle" style="color: #e74c3c; margin-right: 10px;"></i>Thêm Phim Mới
                        </div>
                        <div class="admin-topbar-subtitle">Nhập thông tin phim và tải lên tệp tin</div>
                    </div>
                    <div class="admin-topbar-actions">
                        <a href="admin" class="admin-btn admin-btn-outline">
                            <i class="fas fa-chart-line"></i> Dashboard
                        </a>
                    </div>
                </div>

                <div class="admin-page-content">

                    <c:if test="${not empty sessionScope.error}">
                        <div style="background: rgba(231,76,60,0.1); border: 1px solid rgba(231,76,60,0.3); border-radius: 10px; padding: 14px 20px; margin-bottom: 20px; color: #e74c3c; display: flex; align-items: center; gap: 10px;">
                            <i class="fas fa-exclamation-circle"></i> ${sessionScope.error}
                            <% session.removeAttribute("error"); %>
                        </div>
                    </c:if>

                    <div class="admin-card">
                        <div class="admin-card-header">
                            <div class="admin-card-title">
                                <div class="card-icon"><i class="fas fa-edit"></i></div>
                                Thông tin chi tiết phim
                            </div>
                        </div>
                        <div style="padding: 32px;">
                            <form action="add-movie" method="post" enctype="multipart/form-data" class="admin-form">
                                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 24px;">

                                    <!-- Cột trái -->
                                    <div class="form-column">
                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Tên phim</label>
                                            <input type="text" name="name" class="admin-form-control" placeholder="Tên phim chính thức" required />
                                        </div>

                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Mô tả nội dung</label>
                                            <textarea name="description" class="admin-form-control" rows="5" placeholder="Tóm tắt ngắn gọn nội dung phim..."></textarea>
                                        </div>

                                        <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 16px;">
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Thể loại</label>
                                                <select name="categoryId" class="admin-form-control">
                                                    <c:forEach var="c" items="${categories}">
                                                        <option value="${c.id}">${c.name}</option>
                                                    </c:forEach>
                                                </select>
                                            </div>
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Loại phim</label>
                                                <select name="type" class="admin-form-control">
                                                    <option value="1">Phim lẻ</option>
                                                    <option value="2">Phim bộ</option>
                                                </select>
                                            </div>
                                        </div>

                                        <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 16px;">
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Ngày phát hành</label>
                                                <input type="date" name="publishedDate" class="admin-form-control" required />
                                            </div>
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Trạng thái</label>
                                                <input type="text" name="status" class="admin-form-control" placeholder="VD: FHD Vietsub" />
                                            </div>
                                        </div>

                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Tùy chọn</label>
                                            <div style="display: flex; gap: 20px; align-items: center; margin-top: 5px;">
                                                <label style="display: flex; align-items: center; gap: 8px; cursor: pointer; color: var(--admin-text); font-size: 14px;">
                                                    <input type="checkbox" name="isFree" checked style="width: 18px; height: 18px; accent-color: var(--admin-accent);"> 
                                                    Công khai miễn phí
                                                </label>
                                            </div>
                                        </div>
                                    </div>

                                    <!-- Cột phải -->
                                    <div class="form-column">
                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Ảnh bìa (Poster)</label>
                                            <input type="file" name="imageFile" class="admin-form-control" accept="image/*" />
                                            <div style="margin-top: 8px; font-size: 11px; color: var(--admin-muted);">Hoặc nhập link ảnh:</div>
                                            <input type="text" name="image" class="admin-form-control" placeholder="https://example.com/poster.jpg" style="margin-top: 4px;" />
                                        </div>

                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Trailer Phim</label>
                                            <input type="file" name="trailerFile" class="admin-form-control" accept="video/*" />
                                            <div style="margin-top: 8px; font-size: 11px; color: var(--admin-muted);">Hoặc link trailer YouTube:</div>
                                            <input type="text" name="trailerLink" class="admin-form-control" placeholder="URL YouTube hoặc mã ID" style="margin-top: 4px;" />
                                        </div>

                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Link Phim (Dành cho phim lẻ)</label>
                                            <input type="text" name="movieLink" class="admin-form-control" placeholder="Link stream hoặc embed" />
                                        </div>

                                        <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 16px;">
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Đạo diễn</label>
                                                <input type="text" name="director" class="admin-form-control" placeholder="Tên (các) đạo diễn" />
                                            </div>
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Thời lượng</label>
                                                <input type="text" name="duration" class="admin-form-control" placeholder="VD: 120 phút" />
                                            </div>
                                        </div>

                                        <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 16px;">
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Ngôn ngữ</label>
                                                <input type="text" name="language" class="admin-form-control" placeholder="VD: Tiếng Anh, Vietsub" />
                                            </div>
                                            <div class="admin-form-group">
                                                <label class="admin-form-label">Quốc gia</label>
                                                <input type="text" name="origin" class="admin-form-control" placeholder="VD: Mỹ, Hàn Quốc" />
                                            </div>
                                        </div>

                                        <div class="admin-form-group">
                                            <label class="admin-form-label">Diễn viên</label>
                                            <input type="text" name="actors" class="admin-form-control" placeholder="Ngăn cách bằng dấu phẩy" />
                                        </div>
                                    </div>
                                </div>

                                <div style="margin-top: 32px; padding-top: 24px; border-top: 1px solid var(--admin-border); display: flex; justify-content: flex-end; gap: 12px;">
                                    <a href="admin" class="admin-btn admin-btn-outline" style="min-width: 120px; justify-content: center;">Hủy bỏ</a>
                                    <button type="submit" class="admin-btn admin-btn-primary" style="min-width: 160px; justify-content: center;">
                                        <i class="fas fa-save"></i> Lưu phim mới
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </main>
        </div>

        <script>
            // Preview image if selected
            document.querySelector('input[name="imageFile"]').addEventListener('change', function (e) {
                if (e.target.files && e.target.files[0]) {
                    console.log("File selected: " + e.target.files[0].name);
                }
            });
        </script>
    </body>
</html>
