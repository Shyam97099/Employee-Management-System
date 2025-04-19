
##   Employee Management System - Spring Boot Application
- A Spring Boot-based RESTful web application to manage employees efficiently. It supports employee registration, updating, deletion, and fetching employee data. Built with a clean layered architecture using Java, Spring Boot, JPA, MySQL, and integrated Swagger API documentation.

---
 ## 🚀 Features

---
- ✅ Create new employee records
- ✏️ Update existing employee details
- ❌ Delete employee records
- 🔍 Fetch employee by ID / Email
- 📃 List all employees (with optional pagination & sorting)
- ⚙️ Custom Exception Handling
- 📄 Validations using @Valid
- 📚 Swagger UI for testing APIs
- 🔐 Role-based handling (optional for future enhancement)


---

###  Technologies & Tools

---
### ✅ Backend – Spring Boot

* Spring Web
* Spring Data JPA
* Hibernate ORM
* MySQL Database
* ModelMapper
* Validation API
* Swagger / SpringDoc OpenAPI
---
### 🔧 Dev Tools

---
* IntelliJ IDEA
* Postman
* Maven

---

### 2. Open in IntelliJ IDEA

---
### 3. Build and Run
* Clean Package `mvn clean package`
* Full Bild `mvn clean install`
* Run Application `mvn spring-boot:run`
---
## ✅ Check API on Swagger  UI

> Once the app is running, open this in browser:

http://localhost:8080/swagger-ui/employee/index.html

---
## ✅ Check API on Postman

---

## ✅  Endpoints of this project


| HTTP Method | Endpoint      | Description                                                                     |
|-------------|---------------|---------------------------------------------------------------------------------|
| GET         | `/employee/all` | Get all employees                                                               |
| GET         | `//employee?pageNumber=0&pageSize=8&sortBy=name,asc`  | Get pagenation. Note:- how many data you want to add on a page depends on you ! |
| GET         | `/employees/{id}` | Get employee by ID                                                              |
| POST        | `/employees`  | Create new employee                                                             |
| PUT         | `/employees/{id}` | Update employee                                                                 |
| DELETE      | `/employees/{id}` | Delete employee                                                                 |

---

## ✅ Request Body Example for POST/PUT

---

![Example input/output](images/screenshort/img.png)
![Example input/output](images/screenshort/img3.png)
![Example input/output](images/screenshort/img2.png)



---
### 💻 Developer Info

---

**Shyam Kumar Sharma**  
Java Full Stack Developer  
📧 shyamkumarsharma069@gmail.com  
📍 Bengaluru, India
---

