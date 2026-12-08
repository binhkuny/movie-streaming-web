    <%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="model.Account, model.LoginHistory, java.util.List" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<% Account acc=(Account) session.getAttribute("account"); if (acc==null ||
                    !acc.getRole().equalsIgnoreCase("ADMIN")) { response.sendRedirect("home"); return; } %>
<!DOCTYPE html>
<html lang="vi">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Admin Dashboard - MoviePlay</title>
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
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
                            <c:choose>
                                <c:when test="${currentView == 'login-history'}">
                                    <i class="fas fa-history"
                                       style="color: #e74c3c; margin-right: 10px;"></i>Lịch sử Đăng
                                    nhập
                                </c:when>
                                <c:when test="${currentView == 'accounts'}">
                                    <i class="fas fa-users-cog"
                                       style="color: #e74c3c; margin-right: 10px;"></i>Quản lý Tài khoản
                                </c:when>
                                <c:otherwise>
                                    <i class="fas fa-chart-line"
                                       style="color: #e74c3c; margin-right: 10px;"></i>Dashboard
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="admin-topbar-subtitle">Xin chào, <%= acc.getName() %> — Quản trị
                            viên</div>
                    </div>
                    <div class="admin-topbar-actions">
                        <a href="home" class="admin-btn admin-btn-outline">
                            <i class="fas fa-home"></i> Trang chủ
                        </a>
                        <a href="add-movie" class="admin-btn admin-btn-primary">
                            <i class="fas fa-plus"></i> Thêm Phim
                        </a>
                    </div>
                </div>

                <div class="admin-page-content">

                    <!-- === DASHBOARD VIEW === -->
                    <c:if test="${empty currentView}">

                        <!-- Stat Cards -->
                        <div class="admin-stats-grid">
                            <div class="admin-stat-card red">
                                <div class="admin-stat-icon"><i class="fas fa-film"></i></div>
                                <div class="admin-stat-value">${totalMovies}</div>
                                <div class="admin-stat-label">Tổng số Phim</div>
                            </div>
                            <div class="admin-stat-card blue">
                                <div class="admin-stat-icon"><i class="fas fa-users"></i></div>
                                <div class="admin-stat-value">${totalAccounts}</div>
                                <div class="admin-stat-label">Tổng số Tài khoản</div>
                            </div>
                            <div class="admin-stat-card green">
                                <div class="admin-stat-icon"><i class="fas fa-tags"></i></div>
                                <div class="admin-stat-value">${totalCategories}</div>
                                <div class="admin-stat-label">Thể loại</div>
                            </div>
                            <div class="admin-stat-card purple">
                                <div class="admin-stat-icon"><i class="fas fa-history"></i></div>
                                <div class="admin-stat-value">${loginHistory.size()}</div>
                                <div class="admin-stat-label">Lượt Đăng nhập</div>
                            </div>
                        </div>

                        <!-- Quick Actions -->
                        <div class="admin-card" style="margin-bottom: 24px;">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-bolt"></i></div>
                                    Thao tác nhanh
                                </div>
                            </div>
                            <div style="padding: 24px; display: flex; gap: 16px; flex-wrap: wrap;">
                                <a href="add-movie" class="admin-btn admin-btn-primary">
                                    <i class="fas fa-plus"></i> Thêm Phim mới
                                </a>
                                <a href="manage-category" class="admin-btn admin-btn-outline">
                                    <i class="fas fa-tags"></i> Quản lý Thể loại
                                </a>
                                <a href="home" class="admin-btn admin-btn-outline">
                                    <i class="fas fa-film"></i> Danh sách Phim
                                </a>
                                <a href="admin?view=login-history" class="admin-btn admin-btn-outline">
                                    <i class="fas fa-history"></i> Xem lịch sử đăng nhập
                                </a>
                                <a href="admin?view=orders" class="admin-btn admin-btn-outline">
                                    <i class="fas fa-file-invoice-dollar"></i> Quản lý Giao dịch
                                </a>
                            </div>
                        </div>

                        <!-- Recent Login History (top 10) -->
                        <div class="admin-card">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-history"></i></div>
                                    Đăng nhập gần đây
                                </div>
                                <a href="admin?view=login-history" class="admin-btn admin-btn-outline"
                                   style="padding: 6px 14px; font-size: 12px;">
                                    Xem tất cả →
                                </a>
                            </div>
                            <table class="admin-table">
                                <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Người dùng</th>
                                        <th>Email</th>
                                        <th>Quyền</th>
                                        <th>Thời gian</th>
                                        <th style="text-align: right;">Thao tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="h" items="${loginHistory}" varStatus="s" end="9">
                                        <tr>
                                            <td style="color: #64748b; font-size: 12px;">${s.count}</td>
                                            <td>
                                                <div
                                                    style="display:flex; align-items:center; gap: 10px;">
                                                    <div
                                                        style="width:30px;height:30px;border-radius:6px;background:linear-gradient(135deg,#e74c3c,#9b59b6);display:flex;align-items:center;justify-content:center;font-weight:700;font-size:12px;color:#fff;flex-shrink:0;">
                                                        ${h.accountName.substring(0,1).toUpperCase()}
                                                    </div>
                                                    ${h.accountName}
                                                </div>
                                            </td>
                                            <td style="color: #94a3b8;">${h.accountEmail}</td>
                                            <td>
                                                <span
                                                    class="admin-badge ${h.accountRole.equalsIgnoreCase('ADMIN') ? 'admin' : 'user'}">
                                                    <i
                                                        class="fas fa-${h.accountRole.equalsIgnoreCase('ADMIN') ? 'shield-alt' : 'user'}"></i>
                                                    ${h.accountRole}
                                                </span>
                                            </td>
                                            <td style="color: #94a3b8; font-size: 12px;">
                                                <fmt:formatDate value="${h.loginTime}"
                                                                pattern="dd/MM/yyyy HH:mm:ss" />
                                            </td>
                                            <td style="text-align: right;">
                                                <form action="admin" method="post" style="display: inline;" onsubmit="return confirm('Xóa bản ghi này?');">
                                                    <input type="hidden" name="action" value="delete_login_history">
                                                    <input type="hidden" name="id" value="${h.id}">
                                                    <button type="submit" class="admin-btn-icon delete" title="Xóa bản ghi này" style="padding: 4px; font-size: 10px;">
                                                        <i class="fas fa-trash-alt"></i>
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty loginHistory}">
                                        <tr>
                                            <td colspan="5"
                                                style="text-align:center; padding: 40px; color: #64748b;">
                                                <i class="fas fa-history"
                                                   style="font-size: 32px; display:block; margin-bottom: 10px;"></i>
                                                Chưa có lịch sử đăng nhập
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>

                    </c:if>

                    <!-- === LOGIN HISTORY FULL VIEW === -->
                    <c:if test="${currentView == 'login-history'}">
                        <!-- Status Messages for History Actions -->
                        <c:if test="${param.success == 'deleted_history'}">
                            <div class="admin-alert success" style="margin-bottom: 20px;">
                                <i class="fas fa-check-circle"></i> Đã xóa bản ghi lịch sử đăng nhập.
                            </div>
                        </c:if>
                        <c:if test="${param.success == 'cleared_history'}">
                            <div class="admin-alert success" style="margin-bottom: 20px;">
                                <i class="fas fa-check-circle"></i> Đã xóa toàn bộ lịch sử đăng nhập.
                            </div>
                        </c:if>
                        <c:if test="${param.error == 'failed_history' || param.error == 'failed_clear' || param.error == 'exception'}">
                            <div class="admin-alert error" style="margin-bottom: 20px;">
                                <i class="fas fa-times-circle"></i> Thao tác thất bại. Vui lòng thử lại.
                            </div>
                        </c:if>

                        <div class="admin-card">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-history"></i></div>
                                    Tất cả lịch sử Đăng nhập
                                </div>
                                <div style="display: flex; align-items: center; gap: 15px;">
                                    <span style="font-size: 13px; color: #64748b;">${loginHistory.size()} bản ghi</span>
                                    <c:if test="${not empty loginHistory}">
                                        <form action="admin" method="post" onsubmit="return confirm('Bạn có chắc chắn muốn xóa TOÀN BỘ lịch sử đăng nhập?');">
                                            <input type="hidden" name="action" value="clear_login_history">
                                            <button type="submit" class="admin-btn admin-btn-outline" style="padding: 5px 12px; font-size: 11px; color: #ef4444; border-color: rgba(239, 68, 68, 0.2);">
                                                <i class="fas fa-trash-sweep"></i> Xóa tất cả
                                            </button>
                                        </form>
                                    </c:if>
                                </div>
                            </div>
                            <table class="admin-table">
                                <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Người dùng</th>
                                        <th>Email</th>
                                        <th>Quyền</th>
                                        <th>Thời gian đăng nhập</th>
                                        <th style="text-align: right;">Thao tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="h" items="${loginHistory}" varStatus="s">
                                        <tr>
                                            <td style="color: #64748b; font-size: 12px;">${s.count}</td>
                                            <td>
                                                <div
                                                    style="display:flex; align-items:center; gap: 10px;">
                                                    <div
                                                        style="width:30px;height:30px;border-radius:6px;background:linear-gradient(135deg,#e74c3c,#9b59b6);display:flex;align-items:center;justify-content:center;font-weight:700;font-size:12px;color:#fff;flex-shrink:0;">
                                                        ${h.accountName.substring(0,1).toUpperCase()}
                                                    </div>
                                                    ${h.accountName}
                                                </div>
                                            </td>
                                            <td style="color: #94a3b8;">${h.accountEmail}</td>
                                            <td>
                                                <span
                                                    class="admin-badge ${h.accountRole.equalsIgnoreCase('ADMIN') ? 'admin' : 'user'}">
                                                    <i
                                                        class="fas fa-${h.accountRole.equalsIgnoreCase('ADMIN') ? 'shield-alt' : 'user'}"></i>
                                                    ${h.accountRole}
                                                </span>
                                            </td>
                                            <td style="color: #94a3b8; font-size: 12px;">
                                                <fmt:formatDate value="${h.loginTime}"
                                                               pattern="dd/MM/yyyy HH:mm:ss" />
                                            </td>
                                            <td style="text-align: right;">
                                                <form action="admin" method="post" style="display: inline;" onsubmit="return confirm('Xóa bản ghi này?');">
                                                    <input type="hidden" name="action" value="delete_login_history">
                                                    <input type="hidden" name="id" value="${h.id}">
                                                    <button type="submit" class="admin-btn-icon delete" title="Xóa bản ghi này">
                                                        <i class="fas fa-trash-alt"></i>
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty loginHistory}">
                                        <tr>
                                            <td colspan="6"
                                                style="text-align:center; padding: 60px; color: #64748b;">
                                                <i class="fas fa-history"
                                                   style="font-size: 48px; display:block; margin-bottom: 16px;"></i>
                                                Chưa có lịch sử đăng nhập nào
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
                    </c:if>

                    <!-- === ACCOUNTS VIEW === -->
                    <c:if test="${currentView == 'accounts'}">
                        <!-- Status Messages -->
                        <c:if test="${not empty param.success}">
                            <div class="admin-alert success" style="margin-bottom: 20px;">
                                <i class="fas fa-check-circle"></i> Tài khoản đã được xóa thành công.
                            </div>
                        </c:if>
                        <c:if test="${param.error == 'selfdelete'}">
                            <div class="admin-alert error" style="margin-bottom: 20px;">
                                <i class="fas fa-exclamation-triangle"></i> Bạn không thể tự xóa chính mình!
                            </div>
                        </c:if>
                        <c:if test="${param.error == 'failed'}">
                            <div class="admin-alert error" style="margin-bottom: 20px;">
                                <i class="fas fa-times-circle"></i> Xóa tài khoản thất bại. Vui lòng thử lại.
                            </div>
                        </c:if>

                        <div class="admin-card">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-users-cog"></i></div>
                                    Quản lý Tài khoản Người dùng
                                </div>
                                <span style="font-size: 13px; color: #64748b;">${accounts.size()} người dùng</span>
                            </div>
                            <table class="admin-table">
                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Người dùng</th>
                                        <th>Email</th>
                                        <th>Quyền</th>
                                        <th style="text-align: right;">Thao tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="a" items="${accounts}">
                                        <tr>
                                            <td style="color: #64748b; font-size: 12px;">#${a.id}</td>
                                            <td>
                                                <div style="display:flex; align-items:center; gap: 10px;">
                                                    <div style="width:32px;height:32px;border-radius:8px;background:linear-gradient(135deg,#3498db,#2980b9);display:flex;align-items:center;justify-content:center;font-weight:700;font-size:13px;color:#fff;flex-shrink:0;">
                                                        ${a.name.substring(0,1).toUpperCase()}
                                                    </div>
                                                    <span style="font-weight: 500;">${a.name}</span>
                                                </div>
                                            </td>
                                            <td style="color: #94a3b8;">${a.email}</td>
                                            <td>
                                                <span class="admin-badge ${a.role.equalsIgnoreCase('ADMIN') ? 'admin' : 'user'}">
                                                    <i class="fas fa-${a.role.equalsIgnoreCase('ADMIN') ? 'shield-alt' : 'user'}"></i>
                                                    ${a.role}
                                                </span>
                                            </td>
                                            <td style="text-align: right;">
                                                <c:choose>
                                                    <c:when test="${a.id == sessionScope.account.id}">
                                                        <span style="color: #94a3b8; font-size: 12px; font-style: italic;">Đang đăng nhập</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <form action="admin" method="post" style="display: inline;" onsubmit="return confirm('Bạn có chắc chắn muốn xóa tài khoản này? Hành động này sẽ xóa tất cả dữ liệu liên quan và không thể hoàn tác.');">
                                                            <input type="hidden" name="action" value="delete">
                                                            <input type="hidden" name="id" value="${a.id}">
                                                            <button type="submit" class="admin-btn-icon delete" title="Xóa tài khoản">
                                                                <i class="fas fa-trash-alt"></i>
                                                            </button>
                                                        </form>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:if>

                    <!-- === ORDERS VIEW === -->
                    <c:if test="${currentView == 'orders'}">
                        <!-- Status Messages -->
                        <c:if test="${param.success == 'deleted_order'}">
                            <div class="admin-alert success" style="margin-bottom: 20px;">
                                <i class="fas fa-check-circle"></i> Giao dịch đã được xóa thành công.
                            </div>
                        </c:if>
                        <c:if test="${param.error == 'failed_order' || param.error == 'exception'}">
                            <div class="admin-alert error" style="margin-bottom: 20px;">
                                <i class="fas fa-times-circle"></i> Xóa giao dịch thất bại. Vui lòng thử lại.
                            </div>
                        </c:if>

                        <div class="admin-card">
                            <div class="admin-card-header">
                                <div class="admin-card-title">
                                    <div class="card-icon"><i class="fas fa-file-invoice-dollar"></i></div>
                                    Lịch sử Giao dịch (VNPay)
                                </div>
                                <span style="font-size: 13px; color: #64748b;">${orders.size()} giao dịch</span>
                            </div>
                            <table class="admin-table">
                                <thead>
                                    <tr>
                                        <th>Mã GD</th>
                                        <th>Tài khoản ID</th>
                                        <th>Gói</th>
                                        <th>Số tiền</th>
                                        <th>Ngày GD</th>
                                        <th>Trạng thái</th>
                                        <th>Thông tin</th>
                                        <th style="text-align: right;">Thao tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="o" items="${orders}">
                                        <tr>
                                            <td style="color: #64748b; font-size: 12px; font-family: monospace;">#${o.id}</td>
                                            <td style="font-weight: 500;">User #${o.accountId}</td>
                                            <td>
                                                <span class="admin-badge ${o.packageName == 'VIP' ? 'admin' : (o.packageName == 'SVIP' ? 'svip' : 'user')}" style="background-color: ${o.packageName == 'SVIP' ? '#a855f7' : ''}; color: ${o.packageName == 'SVIP' ? '#fff' : ''};">
                                                    ${o.packageName}
                                                </span>
                                            </td>
                                            <td style="color: #10b981; font-weight: 600;"><fmt:formatNumber value="${o.amount}" type="currency" currencySymbol="đ" maxFractionDigits="0"/></td>
                                            <td style="color: #94a3b8; font-size: 12px;">
                                                <fmt:formatDate value="${o.orderDate}" pattern="dd/MM/yyyy HH:mm:ss" />
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${o.status == 'PAID'}">
                                                        <span class="admin-badge admin" style="background: rgba(16, 185, 129, 0.1); color: #10b981;">
                                                            <i class="fas fa-check-circle"></i> Đã thanh toán
                                                        </span>
                                                    </c:when>
                                                    <c:when test="${o.status == 'FAILED'}">
                                                        <span class="admin-badge" style="background: rgba(239, 68, 68, 0.1); color: #ef4444;">
                                                            <i class="fas fa-times-circle"></i> Thất bại
                                                        </span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="admin-badge" style="background: rgba(245, 158, 11, 0.1); color: #f59e0b;">
                                                            <i class="fas fa-clock"></i> Chờ xử lý
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td style="color: #64748b; font-size: 12px; max-width: 150px; text-overflow: ellipsis; overflow: hidden; white-space: nowrap;" title="${o.orderInfo}">
                                                ${o.orderInfo}
                                            </td>
                                            <td style="text-align: right;">
                                                <form action="admin" method="post" style="display: inline;" onsubmit="return confirm('Bạn có chắc chắn muốn xóa giao dịch này? Hành động này không thể hoàn tác.');">
                                                    <input type="hidden" name="action" value="delete_order">
                                                    <input type="hidden" name="id" value="${o.id}">
                                                    <button type="submit" class="admin-btn-icon delete" title="Xóa giao dịch">
                                                        <i class="fas fa-trash-alt"></i>
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty orders}">
                                        <tr>
                                            <td colspan="8" style="text-align:center; padding: 60px; color: #64748b;">
                                                <i class="fas fa-file-invoice-dollar" style="font-size: 48px; display:block; margin-bottom: 16px; opacity: 0.5;"></i>
                                                Chưa có giao dịch nào
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
                    </c:if>

                </div>
            </main>
        </div>
    </body>

</html>