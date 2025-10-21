# Spring Boot CRUD Application

یک برنامه کامل CRUD با Spring Boot برای مدیریت کاربران با استفاده از PostgreSQL.

## ✨ ویژگی‌ها

### عملیات CRUD کامل
- ✅ **Create** - ایجاد کاربر جدید با اعتبارسنجی کامل
- ✅ **Read** - دریافت تمام کاربران یا یک کاربر خاص
- ✅ **Update** - به‌روزرسانی اطلاعات کاربر
- ✅ **Delete** - حذف کاربر

### قابلیت‌های پیشرفته
- 🔍 جستجوی کاربران بر اساس نام
- 🌍 فیلتر کاربران بر اساس شهر
- 📊 فیلتر کاربران بر اساس محدوده سنی
- 🔄 فعال/غیرفعال کردن کاربران
- 📈 آمارگیری (تعداد کل، فعال، غیرفعال)
- ✅ اعتبارسنجی کامل داده‌ها
- 🚨 مدیریت خطاها با GlobalExceptionHandler
- 📚 مستندسازی API با Swagger/OpenAPI
- ✅ تست‌های یکپارچه (Integration Tests)

## 🗂️ ساختار پروژه

```
spring-boot-crud/
├── src/
│   ├── main/
│   │   ├── java/com/example/crud/
│   │   │   ├── CrudApplication.java          # کلاس اصلی
│   │   │   ├── controller/
│   │   │   │   └── UserController.java       # REST API Controller
│   │   │   ├── entity/
│   │   │   │   └── User.java                 # مدل داده کاربر
│   │   │   ├── repository/
│   │   │   │   └── UserRepository.java       # دسترسی به دیتابیس
│   │   │   ├── service/
│   │   │   │   └── UserService.java          # لایه سرویس
│   │   │   └── exception/
│   │   │       └── GlobalExceptionHandler.java # مدیریت خطاها
│   │   └── resources/
│   │       └── application.properties         # تنظیمات اصلی
│   └── test/
│       ├── java/com/example/crud/
│       │   └── CrudApplicationTests.java      # تست‌های یکپارچه
│       └── resources/
│           └── application-test.properties    # تنظیمات تست
├── pom.xml                                     # وابستگی‌های Maven
└── README.md                                   # مستندات
```

## 📋 پیش‌نیازها

- Java 17 یا بالاتر
- Maven 3.6 یا بالاتر
- PostgreSQL 12 یا بالاتر
- یک IDE مناسب (IntelliJ IDEA، Eclipse، VS Code)

## 🚀 نصب و راه‌اندازی

### 1. نصب PostgreSQL و ایجاد دیتابیس

```bash
# اتصال به PostgreSQL
psql -U postgres

# ایجاد دیتابیس
CREATE DATABASE crud_db;

# ایجاد کاربر (اختیاری)
CREATE USER crud_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE crud_db TO crud_user;
```

### 2. تنظیمات دیتابیس

فایل `src/main/resources/application.properties` را ویرایش کنید:

```properties
# اطلاعات اتصال به PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/crud_db
spring.datasource.username=postgres
spring.datasource.password=postgres  # رمز عبور خود را وارد کنید
```

### 3. نصب وابستگی‌ها

```bash
cd spring-boot-crud
mvn clean install
```

### 4. اجرای برنامه

```bash
mvn spring-boot:run
```

یا از IDE خود کلاس `CrudApplication.java` را اجرا کنید.

## 🧪 اجرای تست‌ها

### اجرای تمام تست‌ها

```bash
mvn test
```

### اجرای یک تست خاص

```bash
mvn test -Dtest=CrudApplicationTests#testCreateUser
```

### توضیحات مهم درباره تست‌ها

- تست‌ها از دیتابیس **H2 در حافظه (In-Memory)** استفاده می‌کنند، نه PostgreSQL
- هر تست به صورت مجزا اجرا می‌شود و دیتابیس بعد از هر تست پاک می‌شود (`@Transactional`)
- نیازی به راه‌اندازی PostgreSQL برای اجرای تست‌ها نیست

## 📡 API Endpoints

پس از اجرای برنامه، API در آدرس زیر در دسترس است:

**Base URL:** `http://localhost:8080/api`

### مدیریت کاربران

| Method | Endpoint | توضیحات |
|--------|----------|----------|
| `GET` | `/users` | دریافت تمام کاربران |
| `GET` | `/users/{id}` | دریافت یک کاربر خاص |
| `POST` | `/users` | ایجاد کاربر جدید |
| `PUT` | `/users/{id}` | به‌روزرسانی کاربر |
| `DELETE` | `/users/{id}` | حذف کاربر |
| `PATCH` | `/users/{id}/toggle-status` | فعال/غیرفعال کردن کاربر |

### جستجو و فیلتر

| Method | Endpoint | توضیحات |
|--------|----------|----------|
| `GET` | `/users/search?name={name}` | جستجوی کاربران بر اساس نام |
| `GET` | `/users/city/{city}` | فیلتر بر اساس شهر |
| `GET` | `/users/age-range?minAge={min}&maxAge={max}` | فیلتر بر اساس سن |
| `GET` | `/users/active` | دریافت کاربران فعال |
| `GET` | `/users/statistics` | دریافت آمار کاربران |

## 📝 مثال‌های استفاده از API

### 1. ایجاد کاربر جدید

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "علی",
    "lastName": "احمدی",
    "email": "ali.ahmadi@example.com",
    "phoneNumber": "09123456789",
    "age": 25,
    "city": "تهران"
  }'
```

**پاسخ:**
```json
{
  "success": true,
  "message": "کاربر با موفقیت ایجاد شد",
  "data": {
    "id": 1,
    "firstName": "علی",
    "lastName": "احمدی",
    "email": "ali.ahmadi@example.com",
    "phoneNumber": "09123456789",
    "age": 25,
    "city": "تهران",
    "active": true,
    "createdAt": "2025-10-21T18:30:00",
    "updatedAt": "2025-10-21T18:30:00"
  }
}
```

### 2. دریافت تمام کاربران

```bash
curl http://localhost:8080/api/users
```

### 3. جستجوی کاربران

```bash
curl http://localhost:8080/api/users/search?name=علی
```

### 4. فعال/غیرفعال کردن کاربر

```bash
curl -X PATCH http://localhost:8080/api/users/1/toggle-status
```

### 5. دریافت آمار

```bash
curl http://localhost:8080/api/users/statistics
```

**پاسخ:**
```json
{
  "success": true,
  "message": "آمار کاربران با موفقیت دریافت شد",
  "data": {
    "totalUsers": 10,
    "activeUsers": 8,
    "inactiveUsers": 2
  }
}
```

## 📚 Swagger UI

برای مشاهده مستندات تعاملی API به آدرس زیر مراجعه کنید:

```
http://localhost:8080/api/swagger-ui.html
```

## 🗄️ مدل داده User

```java
public class User {
    private Long id;                    // شناسه یکتا (تولید خودکار)
    private String firstName;           // نام (الزامی، حداقل 2 کاراکتر)
    private String lastName;            // نام خانوادگی (الزامی، حداقل 2 کاراکتر)
    private String email;               // ایمیل (الزامی، یکتا، فرمت معتبر)
    private String phoneNumber;         // شماره تلفن (الزامی، فرمت معتبر)
    private Integer age;                // سن (الزامی، بین 1 تا 150)
    private String city;                // شهر (الزامی)
    private Boolean active;             // وضعیت (پیش‌فرض: true)
    private LocalDateTime createdAt;    // تاریخ ایجاد (خودکار)
    private LocalDateTime updatedAt;    // تاریخ به‌روزرسانی (خودکار)
}
```

## ⚙️ تنظیمات

### تغییر پورت سرور

```properties
server.port=8080  # پورت دلخواه را وارد کنید
```

### تغییر context path

```properties
server.servlet.context-path=/api  # مسیر دلخواه را وارد کنید
```

### فعال‌سازی نمایش SQL در لاگ

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## 🔒 اعتبارسنجی (Validation)

تمام داده‌های ورودی به صورت خودکار اعتبارسنجی می‌شوند:

- **نام و نام خانوادگی**: حداقل 2 کاراکتر
- **ایمیل**: فرمت معتبر و یکتا بودن
- **شماره تلفن**: فرمت معتبر (09xxxxxxxxx)
- **سن**: بین 1 تا 150
- **شهر**: الزامی

## 🚨 مدیریت خطاها

برنامه دارای یک سیستم مدیریت خطای جامع است:

### انواع خطاها

1. **404 Not Found** - کاربر یافت نشد
2. **400 Bad Request** - داده‌های ورودی نامعتبر
3. **409 Conflict** - ایمیل تکراری
4. **500 Internal Server Error** - خطای سرور

### مثال پاسخ خطا

```json
{
  "success": false,
  "error": "VALIDATION_ERROR",
  "message": "اطلاعات وارد شده نامعتبر است",
  "details": [
    "firstName: نام باید حداقل 2 کاراکتر باشد",
    "email: فرمت ایمیل نامعتبر است"
  ],
  "timestamp": "2025-10-21T18:30:00"
}
```

## 🧪 تست‌های موجود

13 تست یکپارچه (Integration Test) برای اطمینان از صحت عملکرد:

1. ✅ تست ایجاد کاربر
2. ✅ تست دریافت تمام کاربران
3. ✅ تست دریافت کاربر با ID
4. ✅ تست به‌روزرسانی کاربر
5. ✅ تست حذف کاربر
6. ✅ تست فعال/غیرفعال کردن کاربر
7. ✅ تست جستجوی کاربران
8. ✅ تست فیلتر بر اساس شهر
9. ✅ تست فیلتر بر اساس محدوده سنی
10. ✅ تست دریافت آمار
11. ✅ تست اعتبارسنجی داده‌های نامعتبر
12. ✅ تست دریافت کاربر ناموجود
13. ✅ تست بارگذاری Context

## 🛠️ فناوری‌های استفاده شده

- **Spring Boot 3.x** - فریمورک اصلی
- **Spring Data JPA** - دسترسی به دیتابیس
- **PostgreSQL** - دیتابیس اصلی
- **H2 Database** - دیتابیس تست
- **Hibernate** - ORM
- **Bean Validation** - اعتبارسنجی
- **Swagger/OpenAPI** - مستندسازی API
- **JUnit 5** - تست
- **MockMvc** - تست API
- **Maven** - مدیریت وابستگی‌ها

## 📂 دیتابیس

### ساختار جدول Users

```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    age INTEGER NOT NULL,
    city VARCHAR(255) NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

برنامه به صورت خودکار جداول را ایجاد می‌کند (`spring.jpa.hibernate.ddl-auto=update`).

## 🔍 رفع مشکلات رایج

### 1. خطای اتصال به دیتابیس

```
Could not connect to database
```

**راه حل:**
- مطمئن شوید PostgreSQL در حال اجراست
- اطلاعات اتصال در `application.properties` صحیح باشد
- دیتابیس `crud_db` ایجاد شده باشد

### 2. خطای پورت در حال استفاده

```
Port 8080 already in use
```

**راه حل:**
- پورت را در `application.properties` تغییر دهید
- یا پروسه‌ای که پورت 8080 را اشغال کرده، متوقف کنید

### 3. خطای Maven

```
Failed to execute goal
```

**راه حل:**
```bash
mvn clean install -U
```

## 👨‍💻 نویسنده

**MiniMax Agent**

## 📄 مجوز

این پروژه تحت مجوز MIT منتشر شده است.

## 🙏 سپاسگزاری

از Spring Framework و تمام کتابخانه‌های متن‌باز استفاده شده در این پروژه.

---

**نکته مهم:** این پروژه برای اهداف آموزشی و نمایشی طراحی شده است. برای استفاده در محیط تولید، لطفاً امنیت و بهینه‌سازی‌های لازم را اعمال کنید.
