# Golden Thread Designer E-Commerce Website

A role-based e-commerce web application developed using Java Spring Boot, Spring Security, Spring Data JPA, SQL Server, Thymeleaf, and Bootstrap. The platform allows customers to browse designer products, manage shopping carts, place orders, and submit custom product requests, while Admin and Employee users manage products and orders.

## 🚀 Technologies Used

**Backend:**
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

**Frontend:**
- HTML
- CSS
- Bootstrap
- Thymeleaf

**Database:**
- Microsoft SQL Server
- SQL Server Stored Procedures

**Security:**
- Spring Security
- Session-Based Authentication
- BCrypt Password Hashing
- Role-Based Authorization

## 👥 User Roles

The application supports three types of users:

**1. Admin**
- Manage products.
- Manage employees.
- View and manage customer orders.
- Handle custom product requests.
- Access administrative functionalities.

**2. Employee**
- Manage product-related operations.
- View and process customer orders.
- Handle assigned operational activities.

**3. Customer**
- Register and log in securely.
- Browse available designer products.
- Add products to the shopping cart.
- Place and manage orders.
- Submit custom product requests.

## ✨ Key Features

- **User Authentication:** Secure login and registration using Spring Security.
- **Role-Based Access Control:** Separate access permissions for Admin, Employee, and Customer.
- **Password Security:** BCrypt password hashing for secure password storage.
- **Product Management:** Manage designer products and product availability.
- **Shopping Cart:** Add and manage products before placing orders.
- **Order Processing:** Manage customer orders and their status.
- **Custom Requests:** Allow customers to submit customized product requests.
- **Database Integration:** SQL Server integration using Spring Data JPA and stored procedures.
- **Responsive UI:** User-friendly interfaces developed using Thymeleaf and Bootstrap.

## 🗄️ Database

The application uses Microsoft SQL Server as its relational database.

Database operations are implemented using:
- SQL Server tables.
- Stored procedures.
- Spring Data JPA.
- EntityManager and StoredProcedureQuery for stored procedure execution.

The database script is available in the `Database` folder.

**Database Script:** `Database/goldenthread.sql`

## 📂 Project Structure

```text
GoldenThread/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── ...
│       └── resources/
│           ├── templates/
│           ├── static/
│           └── application.properties
│
├── Database/
│   └── goldenthread.sql
│
├── pom.xml
└── README.md
```

How to Run the Project

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in Spring Tool Suite or Eclipse.

3. Create the SQL Server database and execute the script available in:

```text
Database/goldenthread.sql
```

4. Update the database connection details in `application.properties` according to your SQL Server configuration.

5. Update the database credentials locally. Do not commit real passwords or sensitive configuration details.

6. Build the project using Maven:

```bash
mvn clean install
```

7. Run the Spring Boot application.

8. Open the application in your browser using the configured local server port.



