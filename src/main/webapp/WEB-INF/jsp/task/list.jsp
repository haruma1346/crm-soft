<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="d-flex justify-content-between mb-3">
    <p class="text-muted mb-0">Danh sách công việc</p>
    <c:if test="${canManage}">
        <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/tasks/add">
            <i class="bi bi-plus-lg"></i> Thêm công việc
        </a>
    </c:if>
</div>
<div class="card stat-card">
    <div class="table-responsive">
        <table class="table table-hover mb-0 align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Tên việc</th>
                <th>Dự án</th>
                <th>Người làm</th>
                <th>Trạng thái</th>
                <th>Hạn</th>
                <th></th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${tasks}" var="t" varStatus="st">
                <tr>
                    <td>${st.index + 1}</td>
                    <td>${t.name}</td>
                    <td><c:out value="${t.project != null ? t.project.name : '-'}"/></td>
                    <td><c:out value="${t.user != null ? t.user.fullname : '-'}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${t.status != null && t.status.name == 'Đã hoàn thành'}">
                                <span class="badge bg-success">${t.status.name}</span>
                            </c:when>
                            <c:when test="${t.status != null && t.status.name == 'Đang thực hiện'}">
                                <span class="badge bg-primary">${t.status.name}</span>
                            </c:when>
                            <c:when test="${t.status != null}">
                                <span class="badge bg-secondary">${t.status.name}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-light text-dark">-</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${t.endDate}</td>
                    <td class="text-end" style="min-width:220px;">
                        <form class="d-inline-flex gap-1 align-items-center"
                              method="post"
                              action="${pageContext.request.contextPath}/tasks/${t.id}/status">
                            <select name="statusId" class="form-select form-select-sm" style="width:150px;">
                                <c:forEach items="${statuses}" var="s">
                                    <option value="${s.id}"
                                            <c:if test="${t.status != null && t.status.id == s.id}">selected</c:if>>${s.name}</option>
                                </c:forEach>
                            </select>
                            <button class="btn btn-sm btn-outline-success" type="submit">Cập nhật</button>
                        </form>
                        <c:if test="${canManage}">
                            <a class="btn btn-outline-primary btn-sm" href="${pageContext.request.contextPath}/tasks/edit/${t.id}">Sửa</a>
                            <a class="btn btn-outline-danger btn-sm"
                               href="${pageContext.request.contextPath}/tasks/delete/${t.id}"
                               onclick="return confirm('Xóa công việc này?')">Xóa</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty tasks}">
                <tr><td colspan="7" class="text-center text-muted py-4">Chưa có công việc</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
