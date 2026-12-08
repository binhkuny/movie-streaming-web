<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Đăng ký tài khoản" scope="request" />
<jsp:include page="includes/minimal-header.jsp" />

<div class="auth-container" style="margin: 40px auto;">
    <div style="text-align: center; margin-bottom: 30px;">
        <a href="home" class="nav-brand" style="margin: 0; display: inline-block;">MoviePlay</a>
    </div>

    <div class="card" style="padding: 40px 30px; border: 1px solid rgba(255,255,255,0.1);">
        <h2 style="text-align: center; margin-bottom: 30px; color: var(--primary-color); font-weight: 700;">Tạo tài khoản</h2>

        <div id="clientError" style="display: none; background: #e50914; border-radius: 8px; padding: 15px; margin-bottom: 25px; color: #fff; text-align: center; font-size: 15px; align-items: center; justify-content: center; gap: 10px; box-shadow: 0 6px 15px rgba(229, 9, 20, 0.4); border: 2px solid rgba(255,255,255,0.2);">
            <i class="fas fa-exclamation-triangle" style="font-size: 18px;"></i> 
            <span id="errorText" style="font-weight: 700;">Vui lòng điền đầy đủ các thông tin!</span>
        </div>

        <c:if test="${not empty error}">
            <div id="serverError"
                 style="background: #e50914; border-radius: 8px; padding: 15px; margin-bottom: 25px; color: #fff; text-align: center; font-size: 15px; display: flex; align-items: center; justify-content: center; gap: 10px; box-shadow: 0 6px 15px rgba(229, 9, 20, 0.4); border: 2px solid rgba(255,255,255,0.2);">
                <i class="fas fa-exclamation-triangle" style="font-size: 18px;"></i> 
                <span style="font-weight: 700;">${error}</span>
            </div>
        </c:if>

        <form action="register" method="post" id="registerForm" novalidate>
            <div class="form-group">
                <label class="form-label" id="label-name">Họ tên</label>
                <input type="text" name="name" id="name" class="form-control" value="${param.name}"
                       placeholder="Nhập họ và tên" style="background: rgba(255,255,255,0.05);" />
            </div>

            <div class="form-group">
                <label class="form-label" id="label-email">Email</label>
                <input type="email" name="email" id="email" class="form-control" value="${param.email}"
                       placeholder="Nhập địa chỉ email" style="background: rgba(255,255,255,0.05);" />
            </div>

            <div class="form-group">
                <label class="form-label" id="label-password">Mật khẩu</label>
                <input type="password" name="password" id="password" class="form-control"
                       placeholder="Nhập mật khẩu" style="background: rgba(255,255,255,0.05);" />
            </div>

            <div class="form-group" style="margin-bottom: 30px;">
                <label class="form-label" id="label-confirm">Xác nhận mật khẩu</label>
                <input type="password" name="confirm_password" id="confirm_password" class="form-control"
                       placeholder="Nhập lại mật khẩu" style="background: rgba(255,255,255,0.05);" />
            </div>

            <button type="submit" class="btn btn-primary"
                    style="width: 100%; font-size: 16px; padding: 12px; font-weight: 700; text-transform: uppercase; letter-spacing: 1px;">
                Đăng ký
            </button>
        </form>

        <style>
            .form-control.invalid {
                border-color: #e50914 !important;
                background-color: rgba(229, 9, 20, 0.15) !important;
                box-shadow: 0 0 0 4px rgba(229, 9, 20, 0.3) !important;
            }
            .form-label.invalid {
                color: #e50914 !important;
            }
        </style>

        <script>
            document.getElementById('registerForm').addEventListener('submit', function (e) {
                const ids = ['name', 'email', 'password', 'confirm_password'];
                let isValid = true;
                const clientError = document.getElementById('clientError');
                const serverError = document.getElementById('serverError');

                ids.forEach(id => {
                    const input = document.getElementById(id);
                    const label = document.getElementById('label-' + (id === 'confirm_password' ? 'confirm' : id));
                    if (!input.value.trim()) {
                        input.classList.add('invalid');
                        if (label)
                            label.classList.add('invalid');
                        isValid = false;
                    }
                });

                if (!isValid) {
                    e.preventDefault();
                    clientError.style.display = 'flex';
                    if (serverError)
                        serverError.style.display = 'none';
                    clientError.scrollIntoView({behavior: 'smooth', block: 'center'});
                }
            });

            document.querySelectorAll('.form-control').forEach(input => {
                input.addEventListener('input', function () {
                    this.classList.remove('invalid');
                    const labelId = 'label-' + (this.id === 'confirm_password' ? 'confirm' : this.id);
                    const label = document.getElementById(labelId);
                    if (label)
                        label.classList.remove('invalid');

                    // Hide both client and server errors when user starts typing
                    document.getElementById('clientError').style.display = 'none';
                    const sErr = document.getElementById('serverError');
                    if (sErr)
                        sErr.style.display = 'none';
                });
            });
        </script>

        <div style="text-align: center; margin-top: 25px; display: flex; flex-direction: column; gap: 15px;">
            <div>
                <span style="color: var(--text-muted);">Đã có tài khoản?</span>
                <a href="login.jsp"
                   style="color: var(--primary-color); text-decoration: none; font-weight: 500;">Đăng nhập ngay</a>
            </div>
            <a href="home" style="color: #64748b; text-decoration: none; font-size: 14px; font-weight: 500;">
                <i class="fas fa-arrow-left"></i> Quay lại Trang chủ
            </a>
        </div>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />