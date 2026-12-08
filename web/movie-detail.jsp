<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<% if (request.getAttribute("movie")==null) { response.sendRedirect("home"); return; } %>

<c:set var="pageTitle" value="${movie.name} - Chi tiết phim" scope="request" />
<jsp:include page="includes/header.jsp" />

<div class="main-container">
    <c:if test="${movie == null}">
        <div class="card">
            <p>Không tìm thấy phim.</p>
            <a href="home" class="btn btn-primary">Quay lại trang chủ</a>
        </div>
    </c:if>

    <c:if test="${movie != null}">
        <!-- Hero Section (Landing Page) -->
        <div id="movie-hero" class="movie-hero">
            <div class="hero-backdrop" style="background-image: linear-gradient(to right, rgba(0,0,0,0.9) 30%, rgba(0,0,0,0.4) 100%), url('${movie.image}');"></div>

            <div class="hero-content">
                <div class="hero-poster">
                    <img src="${movie.image}" alt="${movie.name}">
                    <div class="poster-actions">
                        <button onclick="startWatching()" class="btn btn-watch-now">Xem phim</button>
                        <button onclick="watchTrailer('${movie.trailerLink}')" class="btn btn-trailer">Xem Trailer</button>
                    </div>
                </div>
                <div class="hero-info">
                    <h1 class="hero-title">${movie.name}</h1>
                    <h2 class="hero-subtitle">${movie.name} (2025)</h2>

                    <div class="movie-metadata-list">
                        <div class="meta-row">
                            <span class="meta-label">Trạng thái:</span>
                            <span class="meta-value spotlight">${movie.status != null ? movie.status : 'Đang cập nhật'}</span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Đạo diễn:</span>
                            <span class="meta-value">${movie.director != null ? movie.director : 'Đang cập nhật'}</span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Thời lượng:</span>
                            <span class="meta-value">${movie.duration != null ? movie.duration : 'Đang cập nhật'}</span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Ngôn ngữ:</span>
                            <span class="meta-value">${movie.language != null ? movie.language : 'Đang cập nhật'}</span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Năm sản xuất:</span>
                            <span class="meta-value">${fn:substring(movie.publishedDate, 0, 4)}</span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Quốc gia:</span>
                            <span class="meta-value">${movie.origin != null ? movie.origin : 'Đang cập nhật'}</span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Thể loại:</span>
                            <span class="meta-value">
                                <c:forEach var="c" items="${categories}">
                                    <c:if test="${c.id == movie.categoryId}">
                                        ${c.name}
                                    </c:if>
                                </c:forEach>
                            </span>
                        </div>
                        <div class="meta-row">
                            <span class="meta-label">Diễn viên:</span>
                            <span class="meta-value">${movie.actors != null ? movie.actors : 'Đang cập nhật'}</span>
                        </div>
                    </div>

                    <div class="hero-rating">
                        <span class="rating-stars">
                            <c:forEach var="i" begin="1" end="5">
                                <c:choose>
                                    <c:when test="${i <= avgRatingDouble}">★</c:when>
                                    <c:otherwise>☆</c:otherwise>
                                </c:choose>
                            </c:forEach>
                        </span>
                        <span class="rating-text">(${avgRating} điểm / ${fn:length(reviews)} lượt)</span>
                    </div>

                    <c:if test="${not empty sessionScope.account}">
                        <div class="user-actions-row">
                            <form action="${pageContext.request.contextPath}/toggle-watchlist" method="post" style="display:inline;">
                                <input type="hidden" name="movieId" value="${movie.id}">
                                <c:choose>
                                    <c:when test="${isInWatchlist}">
                                        <input type="hidden" name="action" value="remove">
                                        <button type="submit" class="btn-watchlist active">❤️ ĐÃ LƯU</button>
                                    </c:when>
                                    <c:otherwise>
                                        <input type="hidden" name="action" value="add">
                                        <button type="submit" class="btn-watchlist">🤍 YÊU THÍCH</button>
                                    </c:otherwise>
                                </c:choose>
                            </form>
                        </div>
                    </c:if>
                    <div class="movie-description-right">
                        <h3 class="section-title">NỘI DUNG PHIM</h3>
                        <div class="description-content">
                            <!-- Tạm thời bỏ trống theo yêu cầu -->
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Main Viewing Area (Hidden by default) -->
        <div id="viewing-area" style="display: none;">
            <div class="viewing-header">
                <button onclick="backToIntro()" class="btn-back">← Quay lại thông tin</button>
                <h2 class="viewing-title">Đang xem: ${movie.name}</h2>
            </div>

            <div class="video-section">
                <h3 class="video-header">
                    <c:choose>
                        <c:when test="${not empty currentEpisode}">
                            Tập ${currentEpisode.episodeNumber} ${not empty currentEpisode.name ? '- ' : ''} ${currentEpisode.name}
                        </c:when>
                        <c:otherwise>Phim chính</c:otherwise>
                    </c:choose>
                </h3>

                <c:choose>
                    <c:when test="${empty sessionScope.account}">
                        <div class="auth-required-box">
                            <h4>Vui lòng đăng nhập để xem phim</h4>
                            <a href="login.jsp" class="btn btn-primary">Đăng nhập ngay</a>
                        </div>
                    </c:when>
                    <c:when test="${!canWatch}">
                        <div class="vip-required-box" style="text-align:center; padding: 60px 20px; background: linear-gradient(135deg, rgba(229,9,20,0.15), rgba(155,89,182,0.15)); border-radius: 12px; border: 1px solid rgba(229,9,20,0.3);">
                            <div style="font-size: 52px; margin-bottom: 16px;">🔒</div>
                            <h3 style="color: #fff; font-size: 22px; margin-bottom: 10px;">Nội dung dành riêng cho thành viên VIP</h3>
                            <p style="color: #94a3b8; margin-bottom: 24px;">Nâng cấp tài khoản lên VIP hoặc SVIP để xem không giới hạn!</p>
                            <a href="${pageContext.request.contextPath}/upgrade-account" class="btn btn-primary" style="background: linear-gradient(135deg, #E50914, #9b59b6); border: none; padding: 14px 36px; font-size: 16px; font-weight: 700; border-radius: 30px;">🚀 Nâng cấp VIP ngay</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <c:choose>
                            <c:when test="${not empty currentEpisode}">
                                <c:set var="finalVideoLink" value="${currentEpisode.videoLink}" />
                            </c:when>
                            <c:otherwise>
                                <c:set var="finalVideoLink" value="${movie.movieLink}" />
                            </c:otherwise>
                        </c:choose>

                        <c:choose>
                            <c:when test="${not empty finalVideoLink}">
                                <c:choose>
                                    <c:when test="${fn:startsWith(finalVideoLink, 'uploads/')}">
                                        <video id="video-player" src="${pageContext.request.contextPath}/${finalVideoLink}" 
                                               class="main-player" controls>
                                            Trình duyệt không hỗ trợ video.
                                        </video>
                                    </c:when>
                                    <c:otherwise>
                                        <iframe id="video-player" src="${finalVideoLink}"
                                                class="main-player" allowfullscreen allow="autoplay"></iframe>
                                        <script>
                                            function updateIframeSrc() {
                                                var link = "${finalVideoLink}";
                                                if (link.includes("youtube.com/watch?v=")) {
                                                    var videoId = link.split("v=")[1].split("&")[0];
                                                    document.getElementById("video-player").src = "https://www.youtube.com/embed/" + videoId;
                                                }
                                            }
                                            updateIframeSrc();
                                        </script>
                                    </c:otherwise>
                                </c:choose>
                            </c:when>
                            <c:otherwise>
                                <div class="no-video-box">
                                    <p>Link phim đang được cập nhật. Vui lòng quay lại sau.</p>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </c:otherwise>
                </c:choose>
            </div>

            <!-- Episode Selection -->
            <c:if test="${not empty episodes}">
                <div class="episode-container">
                    <h3 class="episode-title">Danh sách tập phim</h3>
                    <div class="episode-list">
                        <c:forEach var="ep" items="${episodes}">
                            <a href="movie-detail?id=${movie.id}&episodeId=${ep.id}" 
                               class="ep-btn ${ep.id == currentEpisode.id ? 'active' : ''}">
                                Tập ${ep.episodeNumber}
                            </a>
                        </c:forEach>
                    </div>
                </div>
            </c:if>
        </div>

        <!-- Review Section (Always Visible or below viewer) -->
        <div class="movie-page-bottom" style="margin-top: 40px;">
            <div class="card">
                <h3 class="section-title">Đánh giá & Bình luận</h3>
                <div class="review-composition">
                    <c:choose>
                        <c:when test="${not empty sessionScope.account}">
                            <form action="add-review" method="POST" class="review-form">
                                <input type="hidden" name="movieId" value="${movie.id}">
                                <div class="rating-input">
                                    <label>Chấm điểm:</label>
                                    <select name="rating" class="form-control" required>
                                        <option value="5">⭐⭐⭐⭐⭐ Tuyệt vời</option>
                                        <option value="4">⭐⭐⭐⭐ Rất tốt</option>
                                        <option value="3">⭐⭐⭐ Bình thường</option>
                                        <option value="2">⭐⭐ Tệ</option>
                                        <option value="1">⭐ Rất tệ</option>
                                    </select>
                                </div>
                                <textarea name="comment" class="form-control" placeholder="Cảm nhận của bạn về bộ phim..." required></textarea>
                                <button type="submit" class="btn btn-primary">Gửi bình luận</button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <div class="login-prompt">
                                <p>Vui lòng đăng nhập để bình luận.</p>
                                <a href="login.jsp" class="btn btn-outline">Đăng nhập</a>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>

                <div class="reviews-list">
                    <c:forEach var="r" items="${reviews}">
                        <div class="review-item">
                            <div class="review-header">
                                <strong>${r.accountName}</strong>
                                <span class="review-stars"><c:forEach begin="1" end="${r.rating}">★</c:forEach></span>
                                <small>${r.createdAt}</small>
                            </div>
                            <p>${r.comment}</p>
                        </div>
                    </c:forEach>
                    <c:if test="${empty reviews}">
                        <p class="empty-msg">Chưa có bình luận nào cho phim này.</p>
                    </c:if>
                </div>
            </div>
        </div>
    </c:if>
</div>

<!-- Trailer Modal -->
<div id="trailer-modal" class="modal">
    <div class="modal-content">
        <span class="close-modal" onclick="closeTrailer()">&times;</span>
        <div class="modal-body">
            <!-- Content injected by JS -->
        </div>
    </div>
</div>

<script>
    var _canWatch = ${canWatch};
    var _isFree = ${movie.free};

    function startWatching() {
        if (!_isFree && !_canWatch) {
            // Show paywall in the viewing area without the movie player
            document.getElementById('movie-hero').style.display = 'none';
            document.getElementById('viewing-area').style.display = 'block';
            window.scrollTo(0, 0);
            return;
        }
        document.getElementById('movie-hero').style.display = 'none';
        document.getElementById('viewing-area').style.display = 'block';
        window.scrollTo(0, 0);

        // Autoplay if video or update iframe
        var player = document.getElementById('video-player');
        if (player && player.tagName === 'VIDEO') {
            player.play();
        }
    }

    function backToIntro() {
        document.getElementById('movie-hero').style.display = 'flex';
        document.getElementById('viewing-area').style.display = 'none';
        var player = document.getElementById('video-player');
        if (player && player.tagName === 'VIDEO') {
            player.pause();
        }
        // Stop iframe if any
        if (player && player.tagName === 'IFRAME') {
            var src = player.src;
            player.src = '';
            player.src = src;
        }
    }

    function watchTrailer(link) {
        if (!link || link.trim() === "" || link === "null") {
            alert("Trailer hiện đang được cập nhật!");
            return;
        }

        var modal = document.getElementById('trailer-modal');
        var modalBody = modal.querySelector('.modal-body');

        // Clear previous content
        modalBody.innerHTML = '';

        if (link.startsWith('uploads/')) {
            // Handle local uploaded video
            var video = document.createElement('video');
            video.id = 'trailer-player';
            video.src = '${pageContext.request.contextPath}/' + link;
            video.className = 'main-player';
            video.controls = true;
            video.autoplay = true;
            video.style.width = '100%';
            video.style.height = '100%';
            modalBody.appendChild(video);
        } else {
            // Handle YouTube/External link
            var iframe = document.createElement('iframe');
            iframe.id = 'trailer-player';
            iframe.frameBorder = '0';
            iframe.allowFullscreen = true;
            iframe.allow = 'autoplay';
            iframe.className = 'main-player';
            iframe.style.width = '100%';
            iframe.style.height = '100%';

            var embedLink = link;
            if (link.includes("youtube.com/watch?v=")) {
                var videoId = link.split("v=")[1].split("&")[0];
                embedLink = "https://www.youtube.com/embed/" + videoId + "?autoplay=1";
            }
            iframe.src = embedLink;
            modalBody.appendChild(iframe);
        }

        modal.style.display = "block";
    }

    function closeTrailer() {
        var modal = document.getElementById('trailer-modal');
        var modalBody = modal.querySelector('.modal-body');
        modalBody.innerHTML = '';
        modal.style.display = "none";
    }

    // Keep player open if episodeId is present in URL
    window.onload = function () {
        const urlParams = new URLSearchParams(window.location.search);
        if (urlParams.has('episodeId')) {
            startWatching();
        }
    };
</script>

<jsp:include page="includes/footer.jsp" />