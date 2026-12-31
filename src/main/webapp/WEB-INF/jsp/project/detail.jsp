<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>

<div class="card stat-card mb-4">
    <div class="card-body">
        <h5>${project.name}</h5>
        <p class="text-muted mb-1">${project.description}</p>
        <div class="small">Thời gian: ${project.startDate} → ${project.endDate}</div>
        <div class="small">Người tạo: ${project.creator.fullname}</div>
    </div>
</div>

<h5 class="mb-3">Thống kê tiến độ dự án</h5>
<jsp:include page="../common/stats-cards.jsp"/>

<div class="row g-3">
    <div class="col-lg-7">
        <div class="card stat-card">
            <div class="card-header bg-white fw-semibold">Thành viên trong dự án</div>
            <div class="table-responsive">
                <table class="table mb-0 align-middle">
                    <thead class="table-light">
                    <tr><th>Họ tên</th><th>Email</th><th></th></tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${members}" var="m">
                        <tr>
                            <td>${m.fullname}</td>
                            <td>${m.email}</td>
                            <td class="text-end">
                                <c:if test="${canManage}">
                                    <a class="btn btn-outline-danger btn-sm"
                                       href="${pageContext.request.contextPath}/projects/${project.id}/members/remove/${m.id}">Gỡ</a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty members}">
                        <tr><td colspan="3" class="text-muted text-center">Chưa có thành viên</td></tr>
                    </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <c:if test="${canManage}">
        <div class="col-lg-5">
            <div class="card stat-card">
                <div class="card-header bg-white fw-semibold">Thêm thành viên</div>
                <div class="card-body">
                    <form method="post" action="${pageContext.request.contextPath}/projects/${project.id}/members/add">
                        <select name="userId" class="form-select mb-3" required>
                            <option value="">-- Chọn nhân viên --</option>
                            <c:forEach items="${allMembers}" var="u">
                                <option value="${u.id}">${u.fullname} (${u.email})</option>
                            </c:forEach>
                        </select>
                        <button type="submit" class="btn btn-primary w-100">Thêm vào dự án</button>
                    </form>
                </div>
            </div>
        </div>
    </c:if>
</div>
<div class="mt-3">
    <a href="${pageContext.request.contextPath}/projects" class="btn btn-outline-secondary">Quay lại</a>
</div>
<jsp:include page="../common/footer.jsp"/>
