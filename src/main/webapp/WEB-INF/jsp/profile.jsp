<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp"/>
<h5 class="mb-3">Thống kê công việc cá nhân</h5>
<jsp:include page="common/stats-cards.jsp"/>
<div class="card stat-card" style="max-width:640px;">
    <div class="card-header bg-white fw-semibold">Cập nhật tài khoản</div>
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/profile/save">
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" class="form-control" value="${user.email}" disabled>
            </div>
            <div class="mb-3">
                <label class="form-label">Họ tên</label>
                <input type="text" name="fullname" class="form-control" value="${user.fullname}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Địa chỉ</label>
                <input type="text" name="address" class="form-control" value="${user.address}">
            </div>
            <div class="mb-3">
                <label class="form-label">Số điện thoại</label>
                <input type="text" name="phone" class="form-control" value="${user.phone}">
            </div>
            <div class="mb-3">
                <label class="form-label">Mật khẩu mới (để trống nếu giữ nguyên)</label>
                <input type="password" name="password" class="form-control">
            </div>
            <button type="submit" class="btn btn-primary">Lưu thay đổi</button>
        </form>
    </div>
</div>
<jsp:include page="common/footer.jsp"/>
