# 📦 Courier and Logistics Tracking System

## 📖 Project Overview

The Courier and Logistics Tracking System is a Java Spring Boot-based backend application designed to manage and automate courier and logistics operations. The application provides a centralized platform for managing customers, delivery agents, packages, shipments, payments, warehouses, and shipment tracking history.

The primary objective of this project is to simplify logistics operations, reduce manual effort, improve shipment visibility, and maintain accurate delivery records.

The application follows a layered architecture and uses RESTful APIs for communication, Spring Security with JWT for authentication and authorization, and PostgreSQL for persistent data storage.

## 🎯 Project Objectives

- Automate courier and logistics management operations.
- Maintain centralized customer and shipment records.
- Track shipments throughout the delivery lifecycle.
- Manage delivery agents and warehouse information.
- Maintain payment and transaction records.
- Provide secure access through JWT-based authentication.
- Improve data accuracy through request validation.
- Develop maintainable and reusable backend components.

## 🚀 Key Features

### 1. Customer Management
- Register and manage customer information.
- Retrieve customer details using unique identifiers.
- Update and delete customer records.
- Maintain customer contact and address information.
- Associate customers with their shipments.

### 2. Delivery Agent Management
- Register and manage delivery agents.
- Maintain delivery agent contact information.
- Associate delivery agents with shipments.
- Retrieve and update delivery agent details.
- Manage delivery-related information.

### 3. Shipment Management
- Create and manage shipment records.
- Maintain unique shipment tracking numbers.
- Store shipment source and destination details.
- Manage shipment weight and delivery information.
- Update shipment status throughout the delivery lifecycle.
- Perform CRUD operations on shipment records.

### 4. Package Management
- Maintain detailed package information.
- Manage package types and dimensions.
- Store package weight and fragile item information.
- Associate package details with shipments.
- Update and retrieve package records.

### 5. Shipment Tracking and Tracking History
- Retrieve shipment information using tracking numbers.
- Monitor the current shipment status.
- Maintain historical shipment status updates.
- Record shipment movement and delivery progress.
- Provide visibility into the shipment lifecycle.

Example shipment lifecycle:

BOOKED → PICKED_UP → IN_TRANSIT → OUT_FOR_DELIVERY → DELIVERED

### 6. Payment Management
- Manage shipment-related payment records.
- Maintain payment amounts and transaction details.
- Track payment status.
- Associate payments with respective shipments.
- Retrieve payment information.

### 7. Warehouse Management
- Create and manage warehouse records.
- Maintain warehouse location and contact information.
- Store warehouse capacity details.
- Update and retrieve warehouse information.
- Support shipment storage management.

### 8. Authentication and Authorization
- Implement authentication using Spring Security.
- Use JSON Web Tokens (JWT) for authenticated API access.
- Protect restricted REST API endpoints.
- Validate JWT tokens for incoming requests.
- Support stateless authentication.

### 9. Global Exception Handling
- Handle application exceptions centrally.
- Provide meaningful error messages.
- Handle invalid requests and missing resources.
- Return appropriate HTTP status codes.
- Maintain consistent API error responses.

### 10. Data Validation
- Validate incoming API request data.
- Prevent invalid and incomplete data submissions.
- Validate mandatory fields.
- Maintain database integrity and consistency.

### 11. DTO-Based Data Transfer
- Use Data Transfer Objects (DTOs) for API communication.
- Separate database entities from API request and response models.
- Control the information exposed through APIs.
- Improve application maintainability.

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Backend programming language |
| Spring Boot | Backend application development |
| Spring MVC | REST API development |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database operations |
| Hibernate | Object Relational Mapping (ORM) |
| PostgreSQL | Relational database management |
| JWT | Token-based authentication |
| Maven | Dependency and build management |
| REST API | Client-server communication |
| JSON | Data exchange format |
| Git | Version control |
| GitHub | Source code management |

## 🏗️ System Architecture

The application follows a layered architecture to separate responsibilities and improve code organization, maintainability, and reusability.

### Controller Layer
Handles incoming HTTP requests, accepts request data, communicates with the service layer, and returns HTTP responses.

### Service Layer
Contains business logic, processes application requirements, performs validations, and coordinates database operations.

### Repository Layer
Interacts with the PostgreSQL database using Spring Data JPA and Hibernate to perform CRUD operations.

### Entity Layer
Represents database tables using Java classes and JPA annotations. It defines entity attributes and relationships.

### DTO Layer
Transfers data between the client and server while controlling the structure of API requests and responses.

### Security Layer
Handles authentication, authorization, JWT token validation, and API access control.

### Exception Layer
Manages application exceptions and provides standardized error responses.

### Utility Layer
Contains reusable helper methods and common application functionalities.

## 🗄️ Database Design

The application uses PostgreSQL as its relational database and Hibernate as its ORM framework.

### Major Entities

- Customer
- DeliveryAgent
- Shipment
- PackageDetails
- Payment
- Warehouse
- TrackingHistory

Entity relationships are managed using JPA mappings such as:

- @OneToOne
- @OneToMany
- @ManyToOne

These relationships help maintain associations between customers, shipments, packages, payments, delivery agents, and tracking records.

## 🌐 REST API Operations

The application uses RESTful web services to perform different operations through HTTP methods.

| HTTP Method | Description |
|-------------|-------------|
| POST | Create new records |
| GET | Retrieve existing records |
| PUT | Update existing records |
| PATCH | Partially update existing records |
| DELETE | Delete existing records |

## 🔄 Application Workflow

1. The user authenticates with the application.
2. The application generates a JWT token after successful authentication.
3. The client includes the JWT token in protected API requests.
4. Customer and package details are registered.
5. A shipment is created with a unique tracking number.
6. Payment information is recorded.
7. A delivery agent is associated with the shipment.
8. Shipment status is updated during transportation.
9. Tracking history is maintained for shipment updates.
10. The shipment status is updated upon successful delivery.

## 🔐 Security Features

- Spring Security integration
- JWT-based authentication
- Token validation
- Protected API endpoints
- Stateless session management
- Request data validation
- Centralized exception handling

## 📚 Concepts Implemented

- Object-Oriented Programming (OOP)
- Dependency Injection (DI)
- Inversion of Control (IoC)
- RESTful Web Services
- CRUD Operations
- Layered Architecture
- Object Relational Mapping (ORM)
- Entity Relationships
- Data Transfer Objects (DTO)
- Authentication and Authorization
- Exception Handling
- Database Integration
- Input Validation
- Java Collections Framework

## 📈 Advantages

- Reduces manual courier management operations.
- Provides centralized shipment information.
- Improves shipment tracking and transparency.
- Maintains historical delivery records.
- Provides secure access to application resources.
- Improves data consistency and reliability.
- Simplifies backend maintenance and future enhancements.

## 🔮 Future Enhancements

- React.js-based responsive frontend.
- Live GPS-based shipment tracking.
- Google Maps integration.
- Email and SMS notifications.
- Online payment gateway integration.
- QR code and barcode generation.
- Admin dashboard and analytics.
- Automated invoice generation.
- Docker containerization.
- Cloud deployment using AWS.
- Swagger/OpenAPI documentation.
- Unit and integration testing using JUnit and Mockito.
