<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - CRM Soft</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/css/bootstrap.min.css">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">
<div class="card p-4 shadow-sm" style="width: 400px;">
    <h3 class="text-center mb-3 text-primary">CRM SOFT</h3>
    <p class="text-center text-muted small mb-3">admin / leader / member @gmail.com — mật khẩu 123456</p>

    <c:if test="${param.error != null}">
        <div class="alert alert-danger py-2">Sai email hoặc mật khẩu.</div>
    </c:if>
    <c:if test="${param.logout != null}">
        <div class="alert alert-success py-2">Đã đăng xuất.</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/perform_login" method="POST">
        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="username" class="form-control" placeholder="admin@gmail.com" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Mật khẩu</label>
            <input type="password" name="password" class="form-control" placeholder="******" required>
        </div>
        <button type="submit" class="btn btn-primary w-100">Đăng nhập</button>
    </form>
</div>
</body>
</html>
