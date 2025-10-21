# تغییرات انجام شده برای رفع خطای 404 در تست‌ها

## 🐛 مشکل

تمام تست‌های Integration با خطای 404 (Not Found) مواجه می‌شدند:

```
Status expected:<200> but was:<404>
```

## 🔍 علت اصلی

مشکل در تنظیمات `context-path` بود:

1. در `application.properties` اصلی:
   ```properties
   server.servlet.context-path=/api
   ```

2. تست‌ها از URL های `/api/users` استفاده می‌کردند

3. **اما**: وقتی `context-path=/api` تنظیم شده باشد، MockMvc به صورت **خودکار** `/api` را به ابتدای URL ها اضافه می‌کند!

4. نتیجه: URL نهایی می‌شد `/api/api/users` که منجر به خطای 404 می‌شد!

## ✅ راه حل

### تغییر 1: اضافه کردن context-path به تنظیمات تست

**فایل:** `src/test/resources/application-test.properties`

**اضافه شده:**
```properties
server.servlet.context-path=/api
```

این باعث می‌شود که MockMvc بداند باید `/api` را به URL ها اضافه کند.

### تغییر 2: حذف `/api` از URL های تست

**فایل:** `src/test/java/com/example/crud/CrudApplicationTests.java`

**قبل:**
```java
mockMvc.perform(post("/api/users"))
```

**بعد:**
```java
mockMvc.perform(post("/users"))
```

**لیست تغییرات URL:**
- `/api/users` → `/users`
- `/api/users/{id}` → `/users/{id}`
- `/api/users/search` → `/users/search`
- `/api/users/city/{city}` → `/users/city/{city}`
- `/api/users/age-range` → `/users/age-range`
- `/api/users/statistics` → `/users/statistics`
- `/api/users/{id}/toggle-status` → `/users/{id}/toggle-status`

## 📊 نتیجه

حالا تمام 13 تست باید با موفقیت اجرا شوند:

```bash
mvn test
```

**نتیجه مورد انتظار:**
```
Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
```

## 🎯 درس آموخته شده

**قاعده کلی برای MockMvc:**

1. اگر `server.servlet.context-path` تنظیم شده:
   - در تست‌ها از URL بدون context-path استفاده کنید
   - مثال: `/users` به جای `/api/users`

2. اگر `server.servlet.context-path` تنظیم نشده:
   - در تست‌ها از URL کامل استفاده کنید
   - مثال: `/users`

3. MockMvc به صورت خودکار context-path را به URL ها اضافه می‌کند

## 🔧 نحوه تست

### تست تمام موارد:
```bash
mvn clean test
```

### تست یک مورد خاص:
```bash
mvn test -Dtest=CrudApplicationTests#testCreateUser
```

### با نمایش خروجی:
```bash
mvn test -X
```

## ✨ تغییرات دیگر

- به‌روزرسانی کامل `README.md` با توضیحات جامع
- اضافه کردن مثال‌های cURL برای تست API
- اضافه کردن بخش رفع مشکلات رایج
- توضیحات کامل در مورد ساختار پروژه

---

**تاریخ:** 2025-10-21  
**نسخه:** 1.0 (Fixed)
