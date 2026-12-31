<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="d-flex justify-content-between mb-3">
    <p class="text-muted mb-0">Quản lý quyền người dùng</p>
    <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/roles/add">
        <i class="bi bi-plus-lg"></i> Thêm quyền
    </a>
</div>
<c:if test="${param.error == 'in_use'}">
    <div class="alert alert-warning">Không xóa được: còn user đang dùng quyền này.</div>
</c:if>
<div class="card stat-card">
    <div class="table-responsive">
        <table class="table table-hover mb-0 align-middle">
            <thead class="table-light">
            <tr><th>#</th><th>Tên quyền</th><th>Mô tả</th><th></th></tr>
            </thead>
            <tbody>
            <c:forEach items="${roles}" var="r" varStatus="st">
                <tr>
                    <td>${st.index + 1}</td>
                    <td>${r.name}</td>
                    <td>${r.description}</td>
                    <td class="text-end">
                        <a class="btn btn-outline-primary btn-sm" href="${pageContext.request.contextPath}/roles/edit/${r.id}">Sửa</a>
                        <a class="btn btn-outline-danger btn-sm"
                           href="${pageContext.request.contextPath}/roles/delete/${r.id}"
                           onclick="return confirm('Xóa quyền này?')">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
