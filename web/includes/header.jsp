<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page import="dao.CategoryDAO, model.Category, java.util.List, dal.DBContext, java.sql.Connection" %>
<%
    if (request.getAttribute("categories") == null) {
        try {
            Connection conn = DBContext.getConnection();
            CategoryDAO catDAO = new CategoryDAO(conn);
            List<Category> list = catDAO.getAllCategories();
            request.setAttribute("categories", list);
            conn.close();
        } catch (Exception e) {}
    }
%>
<!DOCTYPE html>
<html lang="vi">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>${not empty pageTitle ? pageTitle : 'Movie Web'}</title>
        <!-- Font Awesome and Google Fonts -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css">
        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/assets/css/style.css?v=<%= System.currentTimeMillis() %>">
    </head>

    <body>

        <!-- Unified Navigation Bar -->
        <nav class="navbar">
            <div class="nav-container">
                <!-- Top Row: Logo, Search, User -->
                <div class="nav-top">
                    <a href="${pageContext.request.contextPath}/home" class="nav-brand">MoviePlay</a>

                    <form action="${pageContext.request.contextPath}/home" method="get" class="nav-search"
                          style="position: relative;">
                        <input type="text" id="searchInput" name="search" value="${keyword}"
                               placeholder="Tìm kiếm tên phim..." autocomplete="off" />
                        <div id="suggestionBox" class="suggestion-box"></div>
                        <button type="submit">Tìm kiếm</button>
                        <c:if test="${not empty keyword}">
                            <a href="${pageContext.request.contextPath}/home" class="clear-search">Hủy</a>
                        </c:if>
                    </form>

                    <script>
                        const searchInput = document.getElementById('searchInput');
                        const suggestionBox = document.getElementById('suggestionBox');
                        const contextPath = '${pageContext.request.contextPath}';

                        searchInput.addEventListener('input', function () {
                            const query = this.value.trim();
                            if (query.length < 1) {
                                suggestionBox.style.display = 'none';
                                return;
                            }

                            fetch(contextPath + '/search-suggestion?query=' + encodeURIComponent(query))
                                    .then(response => response.json())
                                    .then(data => {
                                        if (data.length > 0) {
                                            suggestionBox.innerHTML = data.map(m => `
                                            <div class="suggestion-item" onclick="location.href='\${contextPath}/movie-detail?id=\${m.id}'">
                                                <img src="\${m.image}" alt="\${m.name}">
                                                <span>\${m.name}</span>
                                            </div>
                                        `).join('');
                                            suggestionBox.style.display = 'block';
                                        } else {
                                            suggestionBox.style.display = 'none';
                                        }
                                    });
                        });

                        document.addEventListener('click', function (e) {
                            if (!searchInput.contains(e.target) && !suggestionBox.contains(e.target)) {
                                suggestionBox.style.display = 'none';
                            }
                        });
                    </script>

                    <div class="nav-user">
                        <c:choose>
                            <c:when test="${not empty sessionScope.account}">
                                <span>Xin chào, <strong>${sessionScope.account.name}</strong></span>
                                <c:if test="${sessionScope.account.role.equalsIgnoreCase('ADMIN')}">
                                    <span class="badge badge-paid" style="margin-right: 5px;">ADMIN</span>
                                </c:if>
                                <a href="${pageContext.request.contextPath}/profile"
                                   style="color: var(--primary-color);">Cá nhân</a>
                                <a href="${pageContext.request.contextPath}/watchlist"
                                   style="color: var(--primary-color);">Phim yêu thích</a>
                                <a href="${pageContext.request.contextPath}/logout"
                                   style="color: var(--danger-color);">Đăng xuất</a>
                            </c:when>
                            <c:otherwise>
                                <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-login">Đăng
                                    nhập</a>
                                </c:otherwise>
                            </c:choose>
                    </div>
                </div>

                <!-- Bottom Row: Navigation Links -->
                <div class="nav-bottom">
                    <div class="nav-links">
                        <a href="${pageContext.request.contextPath}/home" class="nav-item ${empty param.type && empty param.categoryId ? 'active' : ''}">TRANG CHỦ</a>

                        <div class="nav-item has-mega">
                            <a href="#">THỂ LOẠI <i class="fas fa-chevron-down"></i></a>
                            <div class="mega-menu">
                                <div class="mega-grid">
                                    <c:forEach var="c" items="${categories}">
                                        <a href="${pageContext.request.contextPath}/home?categoryId=${c.id}">${c.name}</a>
                                    </c:forEach>

                                </div>
                            </div>
                        </div>

                        <div class="nav-item has-mega">
                            <a href="#">QUỐC GIA <i class="fas fa-chevron-down"></i></a>
                            <div class="mega-menu">
                                <div class="mega-grid country-grid">
                                    <a href="${pageContext.request.contextPath}/home?country=Trung Quốc">Trung Quốc</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Hàn Quốc">Hàn Quốc</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Thái Lan">Thái Lan</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Hồng Kông">Hồng Kông</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Âu - Mỹ">Âu - Mỹ</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Đài Loan">Đài Loan</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Nhật Bản">Nhật Bản</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Ấn Độ">Ấn Độ</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Canada">Canada</a>
                                    <a href="${pageContext.request.contextPath}/home?country=Khác">Khác</a>
                                </div>
                            </div>
                        </div>

                        <div class="nav-item has-mega dropdown-relative">
                            <a href="#">PHIM MỚI <i class="fas fa-chevron-down"></i></a>
                            <div class="mega-menu year-dropdown">
                                <div class="mega-grid year-grid">
                                    <a href="${pageContext.request.contextPath}/home?year=2026">Phim 2026</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2025">Phim 2025</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2024">Phim 2024</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2023">Phim 2023</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2022">Phim 2022</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2021">Phim 2021</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2020">Phim 2020</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2019">Phim 2019</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2018">Phim 2018</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2017">Phim 2017</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2016">Phim 2016</a>
                                    <a href="${pageContext.request.contextPath}/home?year=2015">Phim 2015</a>
                                </div>
                            </div>
                        </div>
                        <a href="${pageContext.request.contextPath}/home?type=2" class="nav-item ${param.type == '2' ? 'active' : ''}">PHIM BỘ</a>
                        <a href="${pageContext.request.contextPath}/home?type=1" class="nav-item ${param.type == '1' ? 'active' : ''}">PHIM LẺ</a>
                        <a href="${pageContext.request.contextPath}/home?isFree=0" class="nav-item ${param.isFree == '0' ? 'active' : ''}">PHIM MẤT PHÍ</a>
                        <a href="${pageContext.request.contextPath}/home?isFree=1" class="nav-item ${param.isFree == '1' ? 'active' : ''}">PHIM MIỄN PHÍ</a>
                    </div>
                </div>
            </div>
        </nav>

        <!-- Main Content Wrapper opens here, will be closed in footer.jsp -->
        <div class="main-container">