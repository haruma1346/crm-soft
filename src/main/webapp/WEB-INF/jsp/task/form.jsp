<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="card stat-card" style="max-width:680px;">
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/tasks/save">
            <input type="hidden" name="id" value="${task.id}">
            <div class="mb-3">
                <label class="form-label">Tên công việc</label>
                <input type="text" name="name" class="form-control" value="${task.name}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Mô tả</label>
                <textarea name="description" class="form-control" rows="3">${task.description}</textarea>
            </div>
            <div class="mb-3">
                <label class="form-label">Dự án</label>
                <select name="projectId" class="form-select" required>
                    <option value="">-- Chọn dự án --</option>
                    <c:forEach items="${projects}" var="p">
                        <option value="${p.id}" <c:if test="${task.project != null && task.project.id == p.id}">selected</c:if>>
                            ${p.name}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">Người thực hiện</label>
                <select name="userId" class="form-select" required>
                    <option value="">-- Chọn nhân viên --</option>
                    <c:forEach items="${users}" var="u">
                        <option value="${u.id}" <c:if test="${task.user != null && task.user.id == u.id}">selected</c:if>>
                            ${u.fullname} (${u.email})
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">Trạng thái</label>
                <select name="statusId" class="form-select" required>
                    <c:forEach items="${statuses}" var="s">
                        <option value="${s.id}" <c:if test="${task.status != null && task.status.id == s.id}">selected</c:if>>
                            ${s.name}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Ngày bắt đầu</label>
                    <input type="date" name="startDate" class="form-control" value="${task.startDate}">
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Ngày kết thúc</label>
                    <input type="date" name="endDate" class="form-control" value="${task.endDate}">
                </div>
            </div>
            <button type="submit" class="btn btn-primary">Lưu</button>
            <a href="${pageContext.request.contextPath}/tasks" class="btn btn-outline-secondary">Hủy</a>
        </form>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
