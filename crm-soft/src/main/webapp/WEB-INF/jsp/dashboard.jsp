<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="common/header.jsp"/>
<p class="text-muted mb-3">Thống kê tiến độ công việc theo quyền của bạn.</p>
<jsp:include page="common/stats-cards.jsp"/>
<div class="card stat-card">
    <div class="card-body">
        <h5 class="card-title">Hướng dẫn nhanh</h5>
        <ul class="mb-0">
            <c:if test="${currentUser.role.name == 'ROLE_ADMIN'}">
                <li>Quản lý thành viên, quyền, toàn bộ dự án và công việc.</li>
            </c:if>
            <c:if test="${currentUser.role.name == 'ROLE_LEADER'}">
                <li>Quản lý dự án của bạn, thêm nhân viên và phân công công việc.</li>
            </c:if>
            <c:if test="${currentUser.role.name == 'ROLE_MEMBER'}">
                <li>Xem công việc được giao và cập nhật tiến độ.</li>
            </c:if>
        </ul>
    </div>
</div>
<jsp:include page="common/footer.jsp"/>
