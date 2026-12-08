<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Đổi mật khẩu" scope="request" />
<jsp:include page="includes/header.jsp" />

<div class="auth-container">
    <div class="card">
        <h2 style="text-align: center; margin-bottom: 20px; color: var(--primary-color);">Đổi mật khẩu</h2>

        <c:if test="${not empty error}">
            <div
                style="color: var(--danger-color); background: #fff2f0; border: 1px solid #ffccc7; padding: 10px; border-radius: 4px; margin-bottom: 15px;">
                ${error}
            </div>
        </c:if>

        <form action="change-password" method="post">
            <div class="form-group">
                <label class="form-label">Mật khẩu hiện tại:</label>
                <input type="password" name="oldPassword" class="form-control" placeholder="Nhập mật khẩu cũ"
                       required />
            </div>

            <div class="form-group">
                <label class="form-label">Mật khẩu mới:</label>
                <input type="password" name="newPassword" class="form-control" placeholder="Nhập mật khẩu mới"
                       required />
            </div>

            <div class="form-group">
                <label class="form-label">Xác nhận mật khẩu mới:</label>
                <input type="password" name="confirmPassword" class="form-control"
                       placeholder="Nhập lại mật khẩu mới" required />
            </div>

            <button type="submit" class="btn btn-primary btn-block" style="margin-top: 20px;">Cập nhật mật
                khẩu</button>
            <a href="profile" class="btn btn-outline btn-block" style="margin-top: 10px;">Hủy bỏ</a>
        </form>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />