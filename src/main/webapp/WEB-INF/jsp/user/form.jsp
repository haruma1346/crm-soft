<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="card stat-card" style="max-width:640px;">
    <div class="card-body">
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/users/save">
            <input type="hidden" name="id" value="${user.id}">
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" value="${user.email}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Mật khẩu <c:if test="${user.id > 0}"><span class="text-muted">(để trống nếu giữ nguyên)</span></c:if></label>
                <input type="password" name="password" class="form-control" <c:if test="${user.id == 0}">required</c:if>>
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
                <label class="form-label">Quyền</label>
                <select name="role.id" class="form-select" required>
                    <c:forEach items="${roles}" var="r">
                        <option value="${r.id}" <c:if test="${user.role != null && user.role.id == r.id}">selected</c:if>>
                            ${r.name} — ${r.description}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">Lưu</button>
            <a href="${pageContext.request.contextPath}/users" class="btn btn-outline-secondary">Hủy</a>
        </form>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
