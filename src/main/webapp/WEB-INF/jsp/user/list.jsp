<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="d-flex justify-content-between mb-3">
    <p class="text-muted mb-0">Danh sách thành viên hệ thống</p>
    <c:if test="${isAdmin}">
        <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/users/add">
            <i class="bi bi-plus-lg"></i> Thêm thành viên
        </a>
    </c:if>
</div>
<c:if test="${param.error == 'in_use'}">
    <div class="alert alert-warning">Không xóa được: user còn gắn dự án hoặc công việc.</div>
</c:if>
<div class="card stat-card">
    <div class="table-responsive">
        <table class="table table-hover mb-0 align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Họ tên</th>
                <th>Email</th>
                <th>SĐT</th>
                <th>Quyền</th>
                <c:if test="${isAdmin}"><th></th></c:if>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${users}" var="u" varStatus="st">
                <tr>
                    <td>${st.index + 1}</td>
                    <td>${u.fullname}</td>
                    <td>${u.email}</td>
                    <td>${u.phone}</td>
                    <td><span class="badge bg-info text-dark">${u.role.name}</span></td>
                    <c:if test="${isAdmin}">
                        <td class="text-end">
                            <a class="btn btn-outline-primary btn-sm" href="${pageContext.request.contextPath}/users/edit/${u.id}">Sửa</a>
                            <a class="btn btn-outline-danger btn-sm"
                               href="${pageContext.request.contextPath}/users/delete/${u.id}"
                               onclick="return confirm('Xóa thành viên này?')">Xóa</a>
                        </td>
                    </c:if>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
