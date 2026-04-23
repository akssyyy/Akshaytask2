📦 Product API – Spring Boot REST Application
📖 Overview
This project is a Spring Boot REST API created as part of Task 2.
The application provides CRUD (Create, Read, Update, Delete) operations for managing products.
It follows a layered architecture and uses Spring Data JPA, H2 database, and Postman for API testing.

🛠 Technologies Used

Java 17
Spring Boot
Spring Web
Spring Data JPA
H2 In‑Memory Database
Maven
Postman


📂 Project Structure
src/main/java/com/example/product_api
├── controller        # REST controllers
├── service           # Business logic
├── repository        # Database access (JPA)
├── domain            # Entity classes
├── exception         # Custom exceptions and handlers
└── ProductApiApplication.java


🧩 Architecture Description
The application follows a layered architecture:

Controller layer – handles HTTP requests and responses
Service layer – contains business logic
Repository layer – communicates with the database
Domain layer – represents database entities
Exception layer – handles errors globally using @RestControllerAdvice

This design improves readability, maintainability, and separation of concerns.

🗄 Database
The application uses an H2 in‑memory database.
H2 Console

URL: http://localhost:8080/console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (empty)

The database schema is generated automatically at application startup by Hibernate.

🔁 REST API Endpoints
✅ Create Product
POST /api/products
JSON{  "name": "Laptop"}Show more lines

✅ Get All Products
GET /api/products

✅ Get Product by ID
GET /api/products/{id}

✅ Update Product
PUT /api/products/{id}
JSON{  "name": "Gaming Laptop"}``Show more lines

✅ Delete Product
DELETE /api/products/{id}

❗ Exception Handling
If a product with the specified ID does not exist, the API returns:

HTTP Status: 404 Not Found

JSON{  "message": "Product with id 999 not found"}Show more lines
Exception handling is implemented using:

Custom exception class (ProductNotFoundException)
Global handler (@RestControllerAdvice)


🧪 API Testing (Postman)
All endpoints were tested using Postman.
Example Test Flow in Postman:

POST – create a product
GET – retrieve all products
GET by ID – retrieve a specific product
PUT – update a product
DELETE – remove a product
GET invalid ID – verify 404 Not Found error handling

Postman was used to verify both successful responses and error scenarios.

▶ How to Run the Application

Clone the repository
Open the project in IntelliJ IDEA
Run ProductApiApplication
Access the API at http://localhost:8080
Test endpoints using Postman


✅ Conclusion
This project demonstrates:

REST API development with Spring Boot
CRUD operations using Spring Data JPA
In‑memory database integration
Proper exception handling with correct HTTP status codes
Endpoint testing using Postman

The application is fully functional and ready for evaluation or presentation.

SCREENSHOTS✅
<img width="1920" height="1080" alt="Screenshot 2026-04-23 044812" src="https://github.com/user-attachments/assets/af435ede-3109-4976-8b3b-f745d1afa483" />
<img width="1920" height="1080" alt="Screenshot 2026-04-23 050231" src="https://github.com/user-attachments/assets/6d9147ab-055f-4bbd-8612-eb02590fc4b2" />
<img width="1920" height="1080" alt="Screenshot 2026-04-23 045008" src="https://github.com/user-attachments/assets/4b2676f7-74a0-4608-a714-8b4a0413da5a" />
<img width="1920" height="1080" alt="Screenshot 2026-04-23 051935" src="https://github.com/user-attachments/assets/bb5627fd-ccc6-497a-b2b8-25fbe55ca9fd" />
<img width="1920" height="1080" alt="Screenshot 2026-04-23 052359" src="https://github.com/user-attachments/assets/105db3c9-88c6-4ec2-bcf3-fa7b0b12d887" />
<img width="1920" height="1080" alt="Screenshot 2026-04-23 052907" src="https://github.com/user-attachments/assets/fb0533e4-edeb-4a72-be04-de6ee2b5d853" />





