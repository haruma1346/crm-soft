# CRM Soft — Capstone Cybersoft

Spring Boot 3.2 + JSP + PostgreSQL + Spring Security.

## Repository

https://github.com/haruma1346/crm-soft.git

## Yêu cầu môi trường

- **Java:** JDK 17+ (khuyến nghị)
- **Maven:** 3.8+ (hoặc Maven tích hợp trong IDE)
- **Database:** PostgreSQL
- **IDE:** Eclipse (hỗ trợ import dự án Maven)

## Chạy dự án

1. Tạo database PostgreSQL: `crm_db`
2. Kiểm tra hoặc sửa `src/main/resources/application.properties` nếu cần (mặc định user `postgres`, password `123456`)
3. Chạy bằng dòng lệnh:

```bash
mvn spring-boot:run
```

Hoặc import project Maven vào **Eclipse** rồi chạy class `CrmSoftApplication`.

4. Mở http://localhost:8080/login

## Tài khoản demo

| Email | Password | Role |
|-------|----------|------|
| admin@gmail.com | 123456 | ADMIN |
| leader@gmail.com | 123456 | LEADER |
| member@gmail.com | 123456 | MEMBER |

## Chức năng theo đề

- **Admin:** CRUD user/role, mọi dự án & task, dashboard thống kê toàn hệ thống
- **Leader:** CRUD dự án mình tạo, thêm/gỡ member, phân công task, thống kê dự án
- **Member:** xem task được giao, cập nhật tiến độ, thống kê cá nhân (Dashboard/Profile)
