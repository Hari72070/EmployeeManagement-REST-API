# Employee Management REST API

A backend application built using **Java and Spring Boot** to manage employee records through RESTful APIs. It supports creating, retrieving, updating, and deleting employee information using a MySQL database.

## 🚀 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Lombok
- Maven
- RESTful APIs

## ✨ Features

- Create new employee records.
- Retrieve all employee records.
- Retrieve employee details using Employee ID.
- Update existing employee information.
- Delete employee records.
- Store and manage employee data using MySQL.
- CORS configuration for frontend integration.

## 🏗️ Project Architecture

```text
EmployeeManagement
│
├── src/main/java
│   └── com.example.java
│       ├── controller
│       │   └── Hello.java
│       │
│       ├── model
│       │   └── Employee.java
│       │
│       ├── repo
│       │   └── EmployeeRepo.java
│       │
│       └── JavaApplication.java
│
├── src/main/resources
│   └── application.properties
│
└── pom.xml
```

## 🔗 REST API Endpoints

Base URL: `http://localhost:6190`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/hello` | Test API |
| GET | `/empList` | Get all employees |
| POST | `/postEmpList` | Add a new employee |
| GET | `/getEmp/{eid}` | Get employee by ID |
| PUT | `/updateEmp/{eid}` | Update employee details |
| DELETE | `/delEmp/{eid}` | Delete employee by ID |

## 📋 Employee Data Model

The Employee entity contains the following attributes:

| Field | Data Type |
|---|---|
| eid | Integer |
| ename | String |
| salary | Double |
| age | Integer |
| city | String |
| state | String |

## 📥 Sample JSON Request

**POST – `/postEmpList`**

```json
{
  "ename": "Rahul",
  "salary": 35000.0,
  "age": 24,
  "city": "Hyderabad",
  "state": "Telangana"
}
```

## ⚙️ Configuration

1. Install Java and MySQL.
2. Create a MySQL database named `spring`.
3. Configure database credentials in `application.properties`.
4. Import the project into Eclipse or IntelliJ IDEA as a Maven project.
5. Run the `JavaApplication.java` file.

Configure your database credentials using environment variables rather than committing passwords to GitHub.

## ▶️ Running the Application

Using Maven:

```bash
mvn spring-boot:run
```

The application runs on:

`http://localhost:6190`

## 🎯 Learning Outcomes

- Understanding RESTful API development.
- Implementing CRUD operations using Spring Boot.
- Integrating Spring Data JPA with MySQL.
- Working with HTTP methods and JSON data.
- Understanding Controller, Model and Repository layers.

---

**Developed by Harinadh Pullati**
