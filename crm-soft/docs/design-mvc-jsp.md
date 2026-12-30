# CRM Soft — Design (MVC JSP + Service)

**Goal:** Hoàn thiện đề Capstone CRM theo 3 role Admin / Leader / Member.

**Architecture:** Spring MVC Controllers trả JSP; Service + JPA xử lý nghiệp vụ; Spring Security phân quyền theo path + lọc dữ liệu trong Service.

**Tech:** Spring Boot 3.2, JSP + JSTL + Bootstrap 5, PostgreSQL, BCrypt.

## Phạm vi

- CRUD Role, User, Project, Task
- Project members (ManyToMany)
- Cập nhật tiến độ task (Member)
- Dashboard thống kê theo role
- Seed tài khoản demo

## Tài khoản demo

| Email | Password | Role |
|-------|----------|------|
| admin@gmail.com | 123456 | ROLE_ADMIN |
| leader@gmail.com | 123456 | ROLE_LEADER |
| member@gmail.com | 123456 | ROLE_MEMBER |
