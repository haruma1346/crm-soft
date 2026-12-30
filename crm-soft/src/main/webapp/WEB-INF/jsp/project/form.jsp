<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="card stat-card" style="max-width:640px;">
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/projects/save">
            <input type="hidden" name="id" value="${project.id}">
            <div class="mb-3">
                <label class="form-label">Tên dự án</label>
                <input type="text" name="name" class="form-control" value="${project.name}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Mô tả</label>
                <textarea name="description" class="form-control" rows="3">${project.description}</textarea>
            </div>
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Ngày bắt đầu</label>
                    <input type="date" name="startDate" class="form-control" value="${project.startDate}">
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Ngày kết thúc</label>
                    <input type="date" name="endDate" class="form-control" value="${project.endDate}">
                </div>
            </div>
            <button type="submit" class="btn btn-primary">Lưu</button>
            <a href="${pageContext.request.contextPath}/projects" class="btn btn-outline-secondary">Hủy</a>
        </form>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
