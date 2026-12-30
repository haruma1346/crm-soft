<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập</title>
    <!-- Bootstrap 5 CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/css/bootstrap.min.css">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">
    <div class="card p-4 shadow-sm" style="width: 380px;">
        <h3 class="text-center mb-4 text-primary font-weight-bold">CRM SOFT</h3>

        <form action="${pageContext.request.contextPath}/perform_login" method="POST">
            <div class="mb-3">
                <label class="form-label font-weight-bold">Email:</label>
                <input type="email" name="username" class="form-control" placeholder="admin@gmail.com" required>
            </div>
            
            <div class="mb-3">
                <label class="form-label font-weight-bold">Mật khẩu:</label>
                <input type="password" name="password" class="form-control" placeholder="******" required>
            </div>

            <button type="submit" class="btn btn-primary w-100 mt-2">Đăng Nhập</button>
        </form>
    </div>
</body>
</html>