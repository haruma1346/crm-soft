<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${pageTitle} - CRM Soft</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body { background: #f4f6f9; }
        .sidebar {
            width: 240px; min-height: 100vh; background: #1e293b; color: #fff;
            position: fixed; top: 0; left: 0; padding-top: 1rem;
        }
        .sidebar a {
            color: #cbd5e1; text-decoration: none; display: block;
            padding: .7rem 1.25rem; border-radius: .4rem; margin: .15rem .75rem;
        }
        .sidebar a:hover, .sidebar a.active { background: #334155; color: #fff; }
        .sidebar .brand { font-weight: 700; font-size: 1.2rem; padding: .5rem 1.25rem 1.25rem; color: #38bdf8; }
        .content { margin-left: 240px; padding: 1.5rem; }
        .stat-card { border: 0; border-radius: .75rem; box-shadow: 0 1px 3px rgba(0,0,0,.08); }
        .progress { height: 10px; }
    </style>
</head>
<body>
<div class="sidebar">
    <div class="brand"><i class="bi bi-kanban"></i> CRM Soft</div>
    <a href="${pageContext.request.contextPath}/dashboard" class="${activeMenu == 'dashboard' ? 'active' : ''}">
        <i class="bi bi-speedometer2"></i> Dashboard
    </a>
    <c:if test="${currentUser != null && currentUser.role != null && (currentUser.role.name == 'ROLE_ADMIN' || currentUser.role.name == 'ROLE_LEADER')}">
        <a href="${pageContext.request.contextPath}/users" class="${activeMenu == 'users' ? 'active' : ''}">
            <i class="bi bi-people"></i> Thành viên
        </a>
    </c:if>
    <c:if test="${currentUser != null && currentUser.role != null && currentUser.role.name == 'ROLE_ADMIN'}">
        <a href="${pageContext.request.contextPath}/roles" class="${activeMenu == 'roles' ? 'active' : ''}">
            <i class="bi bi-shield-lock"></i> Quyền
        </a>
    </c:if>
    <a href="${pageContext.request.contextPath}/projects" class="${activeMenu == 'projects' ? 'active' : ''}">
        <i class="bi bi-folder"></i> Dự án
    </a>
    <a href="${pageContext.request.contextPath}/tasks" class="${activeMenu == 'tasks' ? 'active' : ''}">
        <i class="bi bi-check2-square"></i> Công việc
    </a>
    <a href="${pageContext.request.contextPath}/profile" class="${activeMenu == 'profile' ? 'active' : ''}">
        <i class="bi bi-person-circle"></i> Tài khoản
    </a>
    <a href="${pageContext.request.contextPath}/logout">
        <i class="bi bi-box-arrow-right"></i> Đăng xuất
    </a>
</div>
<div class="content">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="mb-0">${pageTitle}</h3>
        <div class="text-muted">
            Xin chào, <strong>${currentUser != null ? currentUser.fullname : 'User'}</strong>
            <c:if test="${currentUser != null && currentUser.role != null}">
                <span class="badge bg-secondary ms-1">${currentUser.role.name}</span>
            </c:if>
        </div>
    </div>
