<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="../common/header.jsp"/>
<div class="card stat-card" style="max-width:560px;">
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/roles/save">
            <input type="hidden" name="id" value="${role.id}">
            <div class="mb-3">
                <label class="form-label">Tên quyền (vd: ROLE_ADMIN hoặc ADMIN)</label>
                <input type="text" name="name" class="form-control" value="${role.name}" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Mô tả</label>
                <input type="text" name="description" class="form-control" value="${role.description}">
            </div>
            <button type="submit" class="btn btn-primary">Lưu</button>
            <a href="${pageContext.request.contextPath}/roles" class="btn btn-outline-secondary">Hủy</a>
        </form>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
