<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<% if (request.getAttribute("movies")==null) { response.sendRedirect("home"); return; } %>

<c:set var="pageTitle" value="Trang Chủ - Movie Web" scope="request" />
<jsp:include page="includes/header.jsp" />

<script>
    function showEditForm(id) {
        const form = document.getElementById('edit-form-' + id);
        if (form) form.style.display = 'block';
    }
    function hideEditForm(id) {
        const form = document.getElementById('edit-form-' + id);
        if (form) form.style.display = 'none';
    }
</script>
<style>
    .category-btn {
        margin-right: 10px;
        text-decoration: none;
        padding: 5px 15px;
        border-radius: 15px;
        display: inline-block;
        margin-bottom: 10px;
        transition: all 0.3s;
    }

    .category-btn-active {
        background: var(--primary-color);
        color: white !important;
    }

    .category-btn-inactive {
        background: rgba(255, 255, 255, 0.1);
        color: var(--text-color) !important;
        border: 1px solid rgba(255, 255, 255, 0.2);
    }

    .category-btn:hover {
        opacity: 0.8;
    }
</style>

<div class="main-container">
    <div class="home-container">
        <div class="main-content">
            <!-- ADMIN Toolbar -->
            <c:if test="${not empty sessionScope.account and sessionScope.account.role eq 'ADMIN'}">
                <div style="
                    background: linear-gradient(135deg, rgba(231,76,60,0.12), rgba(155,89,182,0.08));
                    border: 1px solid rgba(231,76,60,0.25);
                    border-radius: 12px;
                    padding: 14px 20px;
                    margin-bottom: 24px;
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    flex-wrap: wrap;
                    gap: 10px;">
                    <div style="display:flex; align-items:center; gap:10px;">
                        <div style="width:34px;height:34px;background:rgba(231,76,60,0.2);border-radius:8px;display:flex;align-items:center;justify-content:center;font-size:16px;">🛡️</div>
                        <div>
                            <div style="font-size:13px;font-weight:700;color:#e74c3c;">CHẾ ĐỘ ADMIN</div>
                            <div style="font-size:11px;color:#94a3b8;">Xin chào ${sessionScope.account.name} — Bạn có thể sửa/xóa phim trực tiếp tại đây</div>
                        </div>
                    </div>
                    <div style="display:flex;gap:8px;flex-wrap:wrap;">
                        <a href="${pageContext.request.contextPath}/admin" style="
                            display:inline-flex;align-items:center;gap:6px;
                            background:#e74c3c;color:#fff;padding:7px 14px;border-radius:8px;
                            text-decoration:none;font-size:12px;font-weight:600;">
                            <i class="fas fa-chart-line"></i> Dashboard
                        </a>
                        <a href="${pageContext.request.contextPath}/add-movie" style="
                            display:inline-flex;align-items:center;gap:6px;
                            background:rgba(255,255,255,0.08);color:#fff;padding:7px 14px;border-radius:8px;
                            text-decoration:none;font-size:12px;font-weight:600;border:1px solid rgba(255,255,255,0.15);">
                            <i class="fas fa-plus"></i> Thêm Phim
                        </a>
                        <a href="${pageContext.request.contextPath}/manage-category" style="
                            display:inline-flex;align-items:center;gap:6px;
                            background:rgba(255,255,255,0.08);color:#fff;padding:7px 14px;border-radius:8px;
                            text-decoration:none;font-size:12px;font-weight:600;border:1px solid rgba(255,255,255,0.15);">
                            <i class="fas fa-tags"></i> Thể loại
                        </a>
                        <a href="${pageContext.request.contextPath}/admin?view=login-history" style="
                            display:inline-flex;align-items:center;gap:6px;
                            background:rgba(255,255,255,0.08);color:#fff;padding:7px 14px;border-radius:8px;
                            text-decoration:none;font-size:12px;font-weight:600;border:1px solid rgba(255,255,255,0.15);">
                            <i class="fas fa-history"></i> Lịch sử
                        </a>
                    </div>
                </div>
            </c:if>

            <!-- Phim Hot Slider -->
            <c:if test="${not empty featureMovies}">
                <div class="hot-movies-container">
                    <div class="hot-movies-header">
                        <h2 class="hot-movies-title">Phim Hot</h2>
                        <div class="slider-controls">
                            <button class="slider-btn" onclick="document.querySelector('.hot-movies-wrapper').scrollBy({left: -400, behavior: 'smooth'})">
                                <i class="fas fa-chevron-left"></i>
                            </button>
                            <button class="slider-btn" onclick="document.querySelector('.hot-movies-wrapper').scrollBy({left: 400, behavior: 'smooth'})">
                                <i class="fas fa-chevron-right"></i>
                            </button>
                        </div>
                    </div>
                    <div class="hot-movies-wrapper">
                        <c:forEach var="m" items="${featureMovies}">
                            <div class="hot-movie-item">
                                <a href="movie-detail?id=${m.id}">
                                    <c:if test="${not empty m.status}">
                                        <div class="hot-movie-badge">${m.status}</div>
                                    </c:if>
                                    <img src="${m.image}" class="hot-movie-poster" alt="${m.name}">
                                    <div class="hot-movie-info">
                                        <h3 class="hot-movie-name">${m.name}</h3>
                                    </div>
                                </a>
                            </div>
                        </c:forEach>
                    </div>
                </div>
            </c:if>




            <c:if test="${not empty categoryId or not empty type or not empty country or not empty year or not empty keyword}">
                <div style="margin-bottom: 20px; color: var(--text-color); font-size: 14px;">
                    <i class="fas fa-filter" style="color: var(--primary-color); margin-right: 8px;"></i>
                    Kết quả lọc: 
                    <c:if test="${not empty keyword}"> Tìm kiếm "<strong>${keyword}</strong>"</c:if>
                    <c:if test="${not empty country}"> Quốc gia "<strong>${country}</strong>"</c:if>
                    <c:if test="${not empty year}"> Năm "<strong>${year}</strong>"</c:if>
                    <c:if test="${not empty type}"> Loại "<strong>${type == 1 ? 'Phim lẻ' : 'Phim bộ'}</strong>"</c:if>
                    <a href="home" style="margin-left: 15px; color: var(--danger-color); text-decoration: none; font-size: 12px;"><i class="fas fa-times"></i> Xóa lọc</a>
                </div>
            </c:if>

            <div class="movie-grid">
                <c:forEach var="m" items="${movies}">
                    <div class="movie-card">
                        <a href="movie-detail?id=${m.id}">
                            <img class="movie-poster" src="${m.image}" alt="${m.name}" />
                            <div class="card-ribbon top-left">${m.type == 1 ? 'Phim lẻ' : 'Phim bộ'}</div>
                        </a>

                        <div class="movie-info">
                            <a href="movie-detail?id=${m.id}" style="text-decoration: none; color: inherit;">
                                <h4 class="movie-title">${m.name}</h4>
                            </a>

                            <c:if test="${not empty sessionScope.account and sessionScope.account.role eq 'ADMIN'}">
                                <div class="movie-admin-actions" style="display: flex; gap: 3px; margin-top: 5px;">
                                    <button onclick="showEditForm('${m.id}')" class="btn btn-warning" style="padding: 2px 5px; font-size: 10px; flex: 1;">Sửa</button>
                                    <a href="manage-episode?movieId=${m.id}" class="btn btn-success" style="padding: 2px 5px; font-size: 10px; flex: 1; text-align: center; text-decoration: none;">Tập</a>
                                    <a href="delete-movie?id=${m.id}" onclick="return confirm('Xóa?')" class="btn btn-danger" style="padding: 2px 5px; font-size: 10px; flex: 1; text-align: center;">Xóa</a>
                                </div>
                                <div id="edit-form-${m.id}" class="edit-form" style="display: none; position: absolute; top:0; left:0; width:100%; height:100%; background: rgba(0,0,0,0.95); z-index: 100; overflow-y: auto; padding: 10px;">
                                    <form action="edit-movie" method="post" enctype="multipart/form-data" style="display: flex; flex-direction: column; gap: 5px;">
                                        <input type="hidden" name="id" value="${m.id}" />
                                        <input type="text" name="name" value="${m.name}" class="form-control" style="font-size: 12px; height: 25px;" required />
                                        <input type="file" name="imageFile" class="form-control" style="font-size: 11px;" />
                                        <input type="text" name="image" value="${m.image}" class="form-control" style="font-size: 12px; height: 25px;" />
                                        <textarea name="description" class="form-control" rows="2" style="font-size: 12px;">${m.description}</textarea>
                                        <input type="date" name="publishedDate" value="${m.publishedDate}" class="form-control" style="font-size: 12px; height: 25px;" required />
                                        <label style="font-size: 11px; color: #fff;"><input type="checkbox" name="isFree" ${m.free ? 'checked' : '' } /> Miễn phí</label>
                                        <select name="categoryId" class="form-control" style="font-size: 12px; height: 25px;">
                                            <c:forEach var="c" items="${categories}">
                                                <option value="${c.id}" ${c.id==m.categoryId ? 'selected' : ''}>${c.name}</option>
                                            </c:forEach>
                                        </select>
                                        <select name="type" class="form-control" style="font-size: 12px; height: 25px;">
                                            <option value="1" ${m.type==1 ? 'selected' : '' }>Phim lẻ</option>
                                            <option value="2" ${m.type==2 ? 'selected' : '' }>Phim bộ</option>
                                        </select>
                                        <input type="text" name="status" value="${m.status}" class="form-control" style="font-size: 12px; height: 25px;" placeholder="Trạng thái" />
                                        <input type="text" name="director" value="${m.director}" class="form-control" style="font-size: 12px; height: 25px;" />
                                        <input type="text" name="duration" value="${m.duration}" class="form-control" style="font-size: 12px; height: 25px;" />
                                        <input type="text" name="language" value="${m.language}" class="form-control" style="font-size: 12px; height: 25px;" />
                                        <input type="text" name="origin" value="${m.origin}" class="form-control" style="font-size: 12px; height: 25px;" />
                                        <textarea name="actors" class="form-control" rows="1" style="font-size: 12px;">${m.actors}</textarea>
                                        <input type="text" name="movieLink" value="${m.movieLink}" class="form-control" style="font-size: 12px; height: 25px;" placeholder="Link phim" />
                                        <input type="text" name="trailerLink" value="${m.trailerLink}" class="form-control" style="font-size: 12px; height: 25px;" placeholder="Link trailer" />
                                        <input type="number" name="views" value="${m.views}" class="form-control" style="font-size: 12px; height: 25px;" placeholder="Lượt xem" />
                                        <div style="display: flex; gap: 5px;">
                                            <button type="submit" class="btn btn-success" style="flex: 1; font-size: 11px; padding: 2px;">Lưu</button>
                                            <button type="button" onclick="hideEditForm('${m.id}')" class="btn btn-outline" style="flex: 1; font-size: 11px; padding: 2px;">Hủy</button>
                                        </div>
                                    </form>
                                </div>
                            </c:if>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <!-- Pagination -->
            <c:if test="${totalPages > 1}">
                <div class="pagination" style="margin-top: 40px; display: flex; justify-content: center; gap: 10px;">
                    <c:if test="${currentPage > 1}">
                        <a href="home?page=${currentPage - 1}&search=${keyword}&categoryId=${categoryId}&type=${type}&country=${country}&year=${year}" class="btn btn-outline" style="padding: 8px 15px; border-radius: 4px; text-decoration: none;">&laquo; Trước</a>
                    </c:if>
                    <c:forEach begin="1" end="${totalPages}" var="i">
                        <a href="home?page=${i}&search=${keyword}&categoryId=${categoryId}&type=${type}&country=${country}&year=${year}" class="btn ${i == currentPage ? 'btn-primary' : 'btn-outline'}" style="padding: 8px 15px; border-radius: 4px; text-decoration: none;">${i}</a>
                    </c:forEach>
                    <c:if test="${currentPage < totalPages}">
                        <a href="home?page=${currentPage + 1}&search=${keyword}&categoryId=${categoryId}&type=${type}&country=${country}&year=${year}" class="btn btn-outline" style="padding: 8px 15px; border-radius: 4px; text-decoration: none;">Sau &raquo;</a>
                    </c:if>
                </div>
            </c:if>
        </div>

        <aside class="sidebar">

            <div class="sidebar-widget">
                <h3 class="widget-title">Trending</h3>
                <div class="trending-tabs">
                    <div class="trend-tab active">Ngày</div>
                    <div class="trend-tab">Tuần</div>
                    <div class="trend-tab">Tháng</div>
                </div>
                <div class="trending-list">
                    <c:forEach var="m" items="${trendingMovies}" varStatus="status">
                        <a href="movie-detail?id=${m.id}" class="trending-item">
                            <div class="trending-rank rank-${status.index + 1}">${status.index + 1}</div>
                            <div class="trending-info">
                                <span class="trending-name">${m.name}</span>
                                <span class="trending-views"><i class="far fa-eye" style="font-size: 10px; margin-right: 4px;"></i>${m.views} lượt xem</span>
                            </div>
                        </a>
                    </c:forEach>
                </div>
            </div>
            <script>
                document.querySelectorAll('.trend-tab').forEach(tab => {
                    tab.addEventListener('click', function() {
                        document.querySelectorAll('.trend-tab').forEach(t => t.classList.remove('active'));
                        this.classList.add('active');
                    });
                });
            </script>
        </aside>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />