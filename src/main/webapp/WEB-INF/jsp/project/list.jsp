<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="d-flex justify-content-between mb-3">
    <p class="text-muted mb-0">Danh sách dự án</p>
    <c:if test="${canManage}">
        <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/projects/add">
            <i class="bi bi-plus-lg"></i> Thêm dự án
        </a>
    </c:if>
</div>
<div class="card stat-card">
    <div class="table-responsive">
        <table class="table table-hover mb-0 align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Tên dự án</th>
                <th>Ngày bắt đầu</th>
                <th>Ngày kết thúc</th>
                <th>Người tạo</th>
                <th></th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${projects}" var="p" varStatus="st">
                <tr>
                    <td>${st.index + 1}</td>
                    <td>${p.name}</td>
                    <td>${p.startDate}</td>
                    <td>${p.endDate}</td>
                    <td><c:out value="${p.creator != null ? p.creator.fullname : '-'}"/></td>
                    <td class="text-end">
                        <a class="btn btn-outline-secondary btn-sm" href="${pageContext.request.contextPath}/projects/detail/${p.id}">Chi tiết</a>
                        <c:if test="${currentUser.role.name == 'ROLE_ADMIN' || (p.creator != null && p.creator.id == currentUser.id)}">
                            <a class="btn btn-outline-primary btn-sm" href="${pageContext.request.contextPath}/projects/edit/${p.id}">Sửa</a>
                            <a class="btn btn-outline-danger btn-sm"
                               href="${pageContext.request.contextPath}/projects/delete/${p.id}"
                               onclick="return confirm('Xóa dự án này?')">Xóa</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
