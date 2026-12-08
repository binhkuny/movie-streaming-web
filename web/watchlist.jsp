<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Phim Yêu Thích" scope="request" />
<jsp:include page="includes/header.jsp" />

<div class="main-container">
    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 25px;">
        <h2 class="section-title" style="margin: 0;">Danh sách Phim Yêu Thích</h2>
    </div>

    <c:if test="${not empty message}">
        <div
            style="background: rgba(46, 125, 50, 0.2); border: 1px solid #4caf50; padding: 15px; border-radius: 8px; margin-bottom: 20px; color: #4caf50;">
            ${message}
        </div>
    </c:if>

    <c:if test="${empty savedMovies}">
        <div class="card" style="text-align: center; padding: 60px 20px;">
            <div style="font-size: 48px; margin-bottom: 15px;">🍿</div>
            <h3 style="color: var(--text-color); margin-bottom: 10px;">Bạn chưa lưu bộ phim nào!</h3>
            <p style="color: var(--text-muted); margin-bottom: 20px;">Hãy lướt trang chủ và tìm những bộ phim
                yêu thích để thêm vào danh sách này nhé.</p>
            <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Khám phá phim ngay</a>
        </div>
    </c:if>

    <div class="movie-grid">
        <c:forEach var="m" items="${savedMovies}">
            <div class="movie-card">
                <a href="${pageContext.request.contextPath}/movie-detail?id=${m.id}">
                    <img class="movie-poster" src="${m.image}" alt="${m.name}" />
                </a>

                <div class="movie-info">
                    <a href="${pageContext.request.contextPath}/movie-detail?id=${m.id}"
                       style="text-decoration: none; color: inherit;">
                        <h4 class="movie-title">${m.name}</h4>
                    </a>

                    <div class="movie-meta">
                        <span>${m.publishedDate}</span>
                        <c:choose>
                            <c:when test="${m.free}">
                                <span class="badge badge-free">Miễn phí</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge badge-paid">Trả phí</span>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <div class="movie-actions">
                        <a href="${pageContext.request.contextPath}/movie-detail?id=${m.id}"
                           class="btn btn-primary" style="flex: 1; text-align: center;">Xem</a>
                        <form action="${pageContext.request.contextPath}/toggle-watchlist" method="post"
                              style="display: inline;">
                            <input type="hidden" name="movieId" value="${m.id}" />
                            <input type="hidden" name="action" value="remove" />
                            <button type="submit" class="btn btn-outline"
                                    style="border-color: var(--danger-color); color: var(--danger-color);"
                                    title="Bỏ yêu thích">
                                Xóa
                            </button>
                        </form>
                    </div>
                </div> <!-- End .movie-info -->
            </div> <!-- End .movie-card -->
        </c:forEach>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />