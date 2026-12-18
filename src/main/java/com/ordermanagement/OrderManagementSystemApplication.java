package com.ordermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderManagementSystemApplication.class, args);
	}

}

























//projectWorkFlow
//1.postman-sends order json
//2.ordercontroller-recives POST request
//3.ordeservice-process orders
//4.orderrepository-saves order
//5.postgresSQL-stores orde permanenly

//
//Project development roadmap
//CRUD working
//
//1. DTO implementation
//   Implemented
//   Separate API data from entity data.
//2. Input validation
//   Implemented
//   Validate customer name, product name, quantity and price.
//3. Global Exception Handling
//   Next step
//   Handle errors with proper HTTP status codes and messages.
//4. Pagination and Sorting
//   
//   Display orders page by page and sort by price or ID.
//5. Search and Filter
//   
//   Search orders by customer name, product name or status.
//6. API Documentation
//   
//   Integrate Swagger UI to document and test APIs.
//7. Final Testing
//   
//   Test all APIs in Postman and verify PostgreSQL data.



//ADMIN Credentials
//{
//"email": "rahul@gmail.com",
//"password": "Rahul@123"
//}  // use post for login 
//{
//    "message": "Login successful",
//    "token": eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJyYWh1bEBnbWFpbC5jb20iLCJpYXQiOjE3OTczMjk1MjgsImV4cCI6MTc5NzMzMzEyOH0.xalLvHQd0bMm1DaRFxvkasSsa72Yeojaocq4r8qwTZA
//    "email": "rahul@gmail.com",
//    "role": "ADMIN"
//}

//

//{
//"email": "user@gmail.com",
//"password": "User@123"
//}
//{
//    "message": "Login successful",
//    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGdtYWlsLmNvbSIsImlhdCI6MTc5NzQwNDU1NywiZXhwIjoxNzk3NDA4MTU3fQ.iF3KdRiZxtAJN1TnzXRy6OPdO_Swp8MPciUYv9veuro",
//    "email": "user@gmail.com",
//    "role": "USER"



//{ 2nd
//    "message": "Registration successful",
//    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0dXNlckBnbWFpbC5jb20iLCJpYXQiOjE3OTc0MDU5ODMsImV4cCI6MTc5NzQwOTU4M30.dX_Z-ePYEtquhdXcGoei-PuBSsjw-FLHYSHfaLLDHkc",
//    "email": "testuser@gmail.com",
//    "role": "USER"
//}


//{  new one
//    "message": "Login successful",
//    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGdtYWlsLmNvbSIsImlhdCI6MTc5NzUwMTM5MiwiZXhwIjoxNzk3NTA0OTkyfQ.wePLubr-q11SQbIfcFSBPhrjbKjY75hpcrooLVz8grI",
//    "email": "user@gmail.com",
//    "role": "USER"


//url
// post  http://localhost:2026/api/auth/login
//http://localhost:2026/api/orders