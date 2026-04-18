# 👨‍💼 Employee Management System — Spring Boot Application

A **Spring Boot-based RESTful web application** to manage employees efficiently. It supports employee registration, updating, deletion, and fetching employee data. Built with a clean layered architecture using **Java**, **Spring Boot**, **JPA**, **MySQL**, and integrated **Swagger API documentation**.

---

## 🚀 Features

- ✅ Create new employee records
- ✏️ Update existing employee details
- ❌ Delete employee records
- 🔍 Fetch employee by ID / Email
- 📃 List all employees (with optional pagination & sorting)
- ⚙️ Custom Exception Handling
- 📄 Validations using `@Valid`
- 📚 Swagger UI for testing APIs
- 🔐 Role-based handling *(optional for future enhancement)*

---

## 🏗️ Tech Stack

### ✅ Backend — Spring Boot

| Technology | Purpose |
|---|---|
| Spring Web | REST API development |
| Spring Data JPA | Data persistence |
| Hibernate ORM | ORM framework |
| MySQL Database | Relational database |
| ModelMapper | DTO mapping |
| Validation API | Request validation (`@Valid`) |
| Swagger / SpringDoc OpenAPI | API documentation & testing |

### 🔧 Dev Tools

| Tool | Purpose |
|---|---|
| IntelliJ IDEA | IDE |
| Postman | API testing |
| Maven | Build tool |

---

## ⚙️ Getting Started

### Prerequisites

- Java 17+
- Maven 3.6+
- MySQL 8.0+
- IntelliJ IDEA (recommended)

### Installation

**1. Clone the repository**
```bash
git clone https://github.com/Shyam97099/employee-management-system.git
cd employee-management-system
```

**2. Configure the database**

Open `src/main/resources/application.properties` and update:
```properties
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**3. Build & Run the application**

```bash
# Clean & Package
mvn clean package

# Full Build
mvn clean install

# Run Application
mvn spring-boot:run
```

The server will start at: `http://localhost:8080`

---

## 📚 API Documentation

### ✅ Swagger UI
Once the app is running, open in browser:
```
http://localhost:8080/swagger-ui/employee/index.html
```

### ✅ Postman
Import the endpoints below and test directly via Postman.

---

## 📬 API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/employee/all` | Get all employees |
| GET | `/employee?pageNumber=0&pageSize=8&sortBy=name,asc` | Get employees with pagination & sorting |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create new employee |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |

> **Note:** For pagination, `pageSize` and `sortBy` values can be customized as per your requirement.

---

## 📝 Request Body Example

### POST `/employee` — Create Employee

```json
{
  "name": "rohit mehta",
  "emailAddress": "ABC@example.com",
  "designation": "Software Developer",
  "jobType": "PART_TIME"
}
```

**Response — `201 Created`:**
```json
{
  "id": 20,
  "name": "rohit mehta",
  "emailAddress": "ABC@example.com",
  "designation": "Software Developer",
  "jobType": "PART_TIME"
}
```

📸 **Postman — Create Employee (POST)**

![Create Employee - POST](screenshots/postman_create_employee.png)

---

### GET `/employee?pageNumber=0&pageSize=8&sortBy=name,asc` — Pagination

| Query Param | Value | Description |
|---|---|---|
| `pageNumber` | `0` | Page index (starts from 0) |
| `pageSize` | `8` | Number of records per page |
| `sortBy` | `name,asc` | Sort by field & order |

**Response — `200 OK`:**
```json
{
  "content": [
    {
      "id": 19,
      "name": "mohit kumar",
      "emailAddress": "mohit@gmail.com",
      "designation": "doctor",
      "jobType": "FULL_TIME"
    },
    {
      "id": 17,
      "name": "ragg",
      "emailAddress": "saf@gmail.com",
      "designation": "Software Developer",
      "jobType": "PART_TIME"
    }
  ]
}
```

📸 **Postman — Get Employees with Pagination (GET)**

![Example input/output](images/screenshort/img.png)
![Example input/output](images/screenshort/img3.png)
![Example input/output](images/screenshort/img2.png)
---

## 📈 Future Enhancements

- [ ] Role-based Access Control (Admin / HR / Employee)
- [ ] Docker Deployment
- [ ] Department & Designation Management

---

## 👨‍💻 Developer Info

**Shyam Kumar Sharma**
- 💼 Java Full Stack Developer
- 📧 shyamkumarsharma069@gmail.com
- 📍 Bengaluru, India
- 🔗 LinkedIn: [linkedin.com/in/shyamkumar97](https://linkedin.com/in/shyamkumar97)
- 💻 GitHub: [github.com/Shyam97099](https://github.com/Shyam97099/Employee-Management-System)

---

## ⭐ Support

If you find this project helpful, please give it a ⭐ on [GitHub](https://github.com/Shyam97099/Employee-Management-System)!
