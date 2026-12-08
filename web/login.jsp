<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <%@page import="model.Account" %>
        <% Account acc=(Account) session.getAttribute("account"); if (acc !=null) { response.sendRedirect("home");
            return; } %>

            <c:set var="pageTitle" value="Đăng nhập" scope="request" />
            <jsp:include page="includes/minimal-header.jsp" />

            <div class="auth-container" style="margin: 40px auto;">
                <div style="text-align: center; margin-bottom: 30px;">
                    <a href="home" class="nav-brand" style="margin: 0; display: inline-block;">MoviePlay</a>
                </div>

                <div class="card" style="padding: 40px 30px; border: 1px solid rgba(255,255,255,0.1);">
                    <h2 style="text-align: center; margin-bottom: 30px; color: var(--primary-color); font-weight: 700;">Đăng nhập</h2>

                    <div id="clientError" style="display: none; background: #e50914; border-radius: 8px; padding: 15px; margin-bottom: 25px; color: #fff; text-align: center; font-size: 15px; align-items: center; justify-content: center; gap: 10px; box-shadow: 0 6px 15px rgba(229, 9, 20, 0.4); border: 2px solid rgba(255,255,255,0.2);">
                        <i class="fas fa-exclamation-triangle" style="font-size: 18px;"></i> 
                        <span id="errorText" style="font-weight: 700;">Vui lòng nhập đầy đủ Email và Mật khẩu!</span>
                    </div>

                    <c:if test="${not empty error}">
                        <div id="serverError"
                            style="background: #e50914; border-radius: 8px; padding: 15px; margin-bottom: 25px; color: #fff; text-align: center; font-size: 15px; display: flex; align-items: center; justify-content: center; gap: 10px; box-shadow: 0 6px 15px rgba(229, 9, 20, 0.4); border: 2px solid rgba(255,255,255,0.2);">
                            <i class="fas fa-exclamation-triangle" style="font-size: 18px;"></i> 
                            <span style="font-weight: 700;">${error}</span>
                        </div>
                    </c:if>

                    <form action="login" method="post" id="loginForm" novalidate>
                        <div class="form-group">
                            <label class="form-label" id="label-email">Email</label>
                            <input type="text" name="email" id="email" class="form-control"
                                placeholder="Nhập email của bạn" style="background: rgba(255,255,255,0.05);" />
                        </div>

                        <div class="form-group" style="margin-bottom: 30px;">
                            <label class="form-label" id="label-password">Mật khẩu</label>
                            <input type="password" name="password" id="password" class="form-control"
                                placeholder="Nhập mật khẩu" style="background: rgba(255,255,255,0.05);" />
                        </div>

                        <button type="submit" class="btn btn-primary"
                            style="width: 100%; font-size: 16px; padding: 12px; font-weight: 700; text-transform: uppercase; letter-spacing: 1px;">
                            Đăng nhập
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
                        document.getElementById('loginForm').addEventListener('submit', function(e) {
                            const email = document.getElementById('email');
                            const password = document.getElementById('password');
                            const labelEmail = document.getElementById('label-email');
                            const labelPassword = document.getElementById('label-password');
                            const clientError = document.getElementById('clientError');
                            const serverError = document.getElementById('serverError');
                            let isValid = true;

                            if (!email.value.trim()) {
                                email.classList.add('invalid');
                                labelEmail.classList.add('invalid');
                                isValid = false;
                            }

                            if (!password.value.trim()) {
                                password.classList.add('invalid');
                                labelPassword.classList.add('invalid');
                                isValid = false;
                            }

                            if (!isValid) {
                                e.preventDefault();
                                clientError.style.display = 'flex';
                                if (serverError) serverError.style.display = 'none';
                                
                                clientError.scrollIntoView({ behavior: 'smooth', block: 'center' });
                            } else {
                                clientError.style.display = 'none';
                            }
                        });

                        document.querySelectorAll('.form-control').forEach(input => {
                            input.addEventListener('input', function() {
                                this.classList.remove('invalid');
                                const label = document.getElementById('label-' + this.id);
                                if(label) label.classList.remove('invalid');
                                
                                // Hide both client and server errors when user starts typing
                                document.getElementById('clientError').style.display = 'none';
                                const sErr = document.getElementById('serverError');
                                if(sErr) sErr.style.display = 'none';
                            });
                        });
                    </script>

                    <div style="text-align: center; margin-top: 25px; display: flex; flex-direction: column; gap: 15px;">
                        <div>
                            <span style="color: var(--text-muted);">Chưa có tài khoản?</span>
                            <a href="register"
                                style="color: var(--primary-color); text-decoration: none; font-weight: 500;">Tạo tài khoản mới</a>
                        </div>
                        <a href="home" style="color: #64748b; text-decoration: none; font-size: 14px; font-weight: 500;">
                            <i class="fas fa-arrow-left"></i> Quay lại Trang chủ
                        </a>
                    </div>
                </div>
            </div>

            <jsp:include page="includes/footer.jsp" />