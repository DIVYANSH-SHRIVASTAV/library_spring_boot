# Library Management System (Spring Boot)

A simple library management backend built with **Spring Boot**.  
This project provides RESTful APIs for managing books, users, loans, etc.  
It’s useful as a learning project or a starting point for a full-stack library application.

---

## ✅ Features

- CRUD operations for books (create, read, update, delete)  
- User management (registration, login)  
- Loan/borrow management (issue, return)  
- Search/filter books by author, year, availability  
- Uses Spring Data JPA for database operations  
- Built on Spring Boot with layered architecture (controller → service → repository)  

---

## 🛠️ Technologies & Tools

- Java (version depending on pom.xml)  
- Spring Boot (Starter Web, Spring Data JPA)  
- Database (e.g., H2 / MySQL / PostgreSQL — configure in `application.properties`)  
- Maven for build management  
- Lombok (optional) for reducing boilerplate  

---

## 🧭 Getting Started

1. Clone the repo:  
   ```bash
   git clone https://github.com/DIVYANSH-SHRIVASTAV/library_spring_boot.git
   cd library_spring_boot/library
   
2.Configure database settings in src/main/resources/application.properties.
Example for MySQL:
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
3.Build & run the application:
mvn clean install
mvn spring-boot:run
4.The APIs will be accessible at:
http://localhost:8080/
📂Project Structure
library/
├── src/
│   ├── main/
│   │   ├── java/com/Library/library/
│   │   │   ├── controller/     ← REST controllers
│   │   │   ├── service/        ← business logic
│   │   │   ├── repository/     ← database access
│   │   │   └── model/          ← entity & DTO classes
│   │   └── resources/
│   │       ├── application.properties
│   │       └── …other resources
├── pom.xml
└── mvnw, mvnw.cmd, etc.
🔍 API Examples

POST /books → Add a new book

GET /books → List all books

GET /books/available → List all currently available books

GET /books/{id} → Get details of a single book

GET /books/author/{authorName} → Filter books by author
