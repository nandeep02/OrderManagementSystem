# Order Management System

A RESTful Order Management System developed using **Java 17, Spring Boot, Spring Security, JWT Authentication, and PostgreSQL**.

This project provides secure order management APIs with role-based access control, user-specific order ownership, validation, exception handling, pagination, sorting, searching, and filtering.

## Key Features

- Complete CRUD operations for orders.
- User registration and login using JWT authentication.
- Role-based authorization (USER and ADMIN).
- BCrypt password encryption.
- User-specific order ownership.
- Pagination and sorting.
- Search orders by customer name and product name.
- Filter orders by status and price range.
- DTO-based request validation.
- Global exception handling.
- Application logging using SLF4J.
- API documentation using Swagger/OpenAPI.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Spring Security | Application security |
| JWT | Authentication |
| PostgreSQL | Database |
| Maven | Dependency management |
| Swagger/OpenAPI | API documentation |
| Postman | API testing |
| Eclipse IDE | Development environment |

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Login and generate JWT |

### Order Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Create an order |
| GET | `/api/orders` | Get accessible orders |
| GET | `/api/orders/{id}` | Get order by ID |
| PUT | `/api/orders/{id}` | Update an order |
| DELETE | `/api/orders/{id}` | Delete an order |

### Search and Filtering

- Search by customer name
- Search by product name
- Filter by order status
- Filter by price range
- Pagination and sorting

## Security

- Stateless authentication using JWT.
- Passwords encrypted using BCrypt.
- Role-based access for USER and ADMIN.
- Users can access their own orders.
- ADMIN users can manage all orders.

## API Documentation

After starting the application, open:

`http://localhost:2026/swagger-ui/index.html`

## Installation and Setup

### Prerequisites

- Java 17 or higher
- Maven
- PostgreSQL
- Eclipse IDE or another Java IDE
- Postman (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/nandeep02/OrderManagementSystem.git
```

### 2. Configure PostgreSQL

Create a database named:

```sql
CREATE DATABASE order_management;
```

### 3. Configure Environment Variables

Set the following environment variables before running the application:

```properties
DB_URL=jdbc:postgresql://localhost:5432/order_management
DB_USERNAME=postgres
DB_PASSWORD=your_database_password
JWT_SECRET=your_base64_encoded_secret
```

Use your own credentials. Never commit actual passwords or secrets.

### 4. Run the Application

Run the main Spring Boot application class from Eclipse, or use:

```bash
mvn spring-boot:run
```

### 5. Access Swagger UI

```text
http://localhost:2026/swagger-ui/index.html
```
<img width="1897" height="845" alt="swagger 1" src="https://github.com/user-attachments/assets/5343a1bc-ac4a-4f84-b1f4-3cd33781350e" />

<img width="1890" height="807" alt="swagger 2" src="https://github.com/user-attachments/assets/00088723-90fc-4f4d-9de6-5ca20147b6b8" />

## Developer

**Nandeep S**  
Java Full Stack Developer | MCA Graduate

- GitHub: https://github.com/nandeep02
- LinkedIn: https://www.linkedin.com/in/nandeeps02/

## Future Enhancements

- Add email notifications for order updates.
- Implement advanced reporting and analytics.
- Add automated unit and integration testing.
- Deploy the application to a cloud platform.

## License

This project is developed for learning and portfolio purposes.
