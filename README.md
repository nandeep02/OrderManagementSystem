# Order Management System

A RESTful Order Management System built using **Java, Spring Boot, Spring Data JPA, and PostgreSQL**. The application provides secure order management with JWT authentication, role-based authorization, and user-specific order ownership.

## Features

- Complete CRUD operations for orders
- JWT-based user authentication
- User registration and login
- Role-based access control (USER and ADMIN)
- BCrypt password encryption
- Order ownership and user-specific access
- Pagination and sorting
- Search orders by customer and product
- Filter orders by status and price range
- DTO-based request and response handling
- Input validation and global exception handling
- Logging using SLF4J
- API documentation using Swagger/OpenAPI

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

## How to Run the Project

1. Clone the repository:

   `git clone https://github.com/nandeep02/OrderManagementSystem.git`

2. Import the project into Eclipse as an existing Maven project.

3. Create a PostgreSQL database.

4. Configure your database username, password, database URL, and JWT secret in `application.properties`.

5. Update Maven dependencies.

6. Run `OrderManagementSystemApplication.java`.

7. Test the APIs using Postman or Swagger UI.

## Developer

**Nandeep S**

GitHub: https://github.com/nandeep02

LinkedIn: https://www.linkedin.com/in/nandeeps02/
