<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<% Account acc=(Account) session.getAttribute("account"); if (acc==null) {
                response.sendRedirect("login.jsp"); return; } %>

<c:set var="pageTitle" value="Thông tin cá nhân" scope="request" />
<jsp:include page="includes/header.jsp" />

<div class="auth-container">
    <div class="card">
        <h2 style="text-align: center; margin-bottom: 20px; color: var(--primary-color);">Thông tin cá nhân</h2>

        <c:if test="${not empty message}">
            <div
                style="color: var(--success-color); background: #f6ffed; border: 1px solid #b7eb8f; padding: 10px; border-radius: 4px; margin-bottom: 15px; text-align: center;">
                ${message}
            </div>
            <% session.removeAttribute("message"); %>
        </c:if>

        <c:if test="${not empty error}">
            <div
                style="color: var(--danger-color); background: #fff1f0; border: 1px solid #ffa39e; padding: 10px; border-radius: 4px; margin-bottom: 15px; text-align: center;">
                ${error}
            </div>
            <% session.removeAttribute("error"); %>
        </c:if>


        <div
            style="background: var(--card-bg); padding: 15px; border-radius: 8px; margin-bottom: 25px; border: 1px solid rgba(255, 255, 255, 0.05); color: var(--text-color);">
            <p style="margin-bottom: 8px;"><strong>Họ Tên:</strong> ${sessionScope.account.name}</p>
            <p style="margin-bottom: 8px;"><strong>Email:</strong> ${sessionScope.account.email}</p>
            <p style="margin-bottom: 8px;"><strong>Trạng thái tài khoản:</strong>
                <c:choose>
                    <c:when test="${sessionScope.account.accountStatus == 'VIP'}">
                        <span class="badge" style="background: #3498db; color: white;">VIP</span>
                    </c:when>
                    <c:when test="${sessionScope.account.accountStatus == 'SVIP'}">
                        <span class="badge" style="background: linear-gradient(45deg, #f1c40f, #f39c12); color: #000; font-weight: bold;">SVIP</span>
                    </c:when>
                    <c:otherwise>
                        <span class="badge" style="background: #555; color: white;">Free</span>
                    </c:otherwise>
                </c:choose>
            </p>
            <c:if test="${sessionScope.account.accountStatus == 'Free' || sessionScope.account.accountStatus == null}">
                <p style="font-size: 13px; color: #aaa; margin-bottom: 12px; font-style: italic;">(Tài khoản Free chỉ có thể xem các phim miễn phí)</p>
            </c:if>
            <c:if test="${sessionScope.account.accountStatus != 'Free' && sessionScope.account.expirationDate != null}">
                <p style="font-size: 13px; color: #b7eb8f; margin-bottom: 12px; font-style: italic;">(Hạn sử dụng đến: ${sessionScope.account.expirationDate})</p>
            </c:if>
            <p style="margin-bottom: 0;"><strong>Vai trò:</strong>
                <c:choose>
                    <c:when test="${sessionScope.account.role.equalsIgnoreCase('ADMIN')}">
                        <span class="badge badge-paid">ADMIN</span>
                    </c:when>
                    <c:otherwise>
                        <span class="badge badge-success">USER</span>
                    </c:otherwise>
                </c:choose>
            </p>
        </div>

        <h3 style="text-align: left; margin-bottom: 15px; font-size: 18px; color: var(--text-color);">Nâng cấp tài khoản</h3>
        <div style="display: flex; gap: 15px; margin-bottom: 25px;">
            <div style="flex: 1; border: 2px solid #3498db; border-radius: 8px; padding: 20px; text-align: center; background: rgba(52, 152, 219, 0.05);">
                <h4 style="color: #3498db; margin-bottom: 15px; font-size: 15px;">Gói 6 tháng<br>(VIP)</h4>
                <p style="font-size: 22px; font-weight: bold; margin-bottom: 20px; color: var(--text-color);">150.000đ</p>
                <form action="upgrade-account" method="post">
                    <input type="hidden" name="type" value="VIP">
                    <button type="submit" class="btn btn-block" style="background: #3498db; color: white; border: none; font-weight: 500; font-size: 14px;">Mua VIP</button>
                </form>
            </div>
            <div style="flex: 1; border: 2px solid #f1c40f; border-radius: 8px; padding: 20px; text-align: center; background: rgba(241, 196, 15, 0.05);">
                <h4 style="color: #f1c40f; margin-bottom: 15px; font-size: 15px;">Gói 1 năm<br>(SVIP)</h4>
                <p style="font-size: 22px; font-weight: bold; margin-bottom: 20px; color: var(--text-color);">200.000đ</p>
                <form action="upgrade-account" method="post">
                    <input type="hidden" name="type" value="SVIP">
                    <button type="submit" class="btn btn-block" style="background: #f1c40f; color: black; border: none; font-weight: 600; font-size: 14px;">Mua SVIP</button>
                </form>
            </div>
        </div>

        <div class="profile-actions"
             style="margin-top: 30px; display: flex; flex-direction: column; gap: 15px;">
            <a href="change-password" class="btn btn-warning btn-block">Đổi mật khẩu</a>
            <a href="home" class="btn btn-outline btn-block">Quay lại trang chủ</a>
        </div>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />