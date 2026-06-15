# Service Finder API

A comprehensive Spring Boot REST API that connects customers with professional service providers such as electricians, plumbers, painters, cleaners, technicians, and other professionals.

---

## Features

### Authentication & Security

* User Registration
* User Login
* JWT Authentication
* Refresh Token Support
* Logout
* Role-Based Access Control (RBAC)
* Secure Protected Endpoints

---

## User Roles

### USER

Can:

* Browse Services
* Browse Providers
* Create Service Requests
* Add Providers to Favorites
* Submit Reviews and Ratings
* Receive Notifications
* Manage Profile

### PROVIDER

Can:

* Manage Provider Profile
* Upload Cover Images
* Upload Gallery Images
* Receive Customer Requests
* Accept Requests
* Reject Requests
* View Reviews
* Update Business Information

### ADMIN

Can:

* Manage Services
* Review Provider Applications
* Approve Provider Applications
* Reject Provider Applications
* Monitor Platform Activity

---

## Service Management

* Create Service
* Get All Services
* Get Service By ID
* Update Service
* Delete Service

---

## Provider Management

* Create Provider
* Get All Providers
* Get Provider By ID
* Update Provider
* Delete Provider
* Search Providers By City
* Search Providers By Service
* Upload Provider Cover Image
* Upload Provider Gallery Images
* View Provider Gallery

---

## Provider Applications

* Apply As Provider
* View My Application
* Approve Application
* Reject Application
* Application Status Tracking

---

## Service Requests

### User Side

* Create Request
* View My Requests
* Track Request Status

### Provider Side

* View Incoming Requests
* Accept Requests
* Reject Requests
* Manage Customer Requests

---

## Favorites System

* Add Provider To Favorites
* Remove Provider From Favorites
* Check Favorite Status
* View My Favorites

---

## Reviews & Ratings

* Add Review
* Update Review
* Delete Review
* One Review Per User Per Provider
* Calculate Average Rating
* View Provider Reviews

---

## Notifications

* Create Notifications
* User Notifications
* Notification Management

---

## User Features

* Get Current User Profile
* Edit Profile
* Change Password
* View User Authorities

---

## Validation & Error Handling

* Bean Validation
* Global Exception Handling
* Custom Exceptions
* Secure API Responses

---

## Pagination

* Paginated Provider Listing

---

## API Documentation

Swagger UI is available after running the application:

http://localhost:8080/swagger-ui/index.html

---

## Technologies Used

### Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* JWT Authentication
* MySQL
* Lombok
* Maven
* Swagger / OpenAPI

### Architecture

* REST API
* Layered Architecture
* DTO Pattern
* Repository Pattern
* Service Layer Pattern

---

## Environment Variables

Create the following environment variables before running the application:

```env
DB_URL=
DB_USERNAME=
DB_PASSWORD=
JWT_SECRET=
```

---

## Running the Project

```bash
git clone <repository-url>

cd service-finder-api

mvn clean install

mvn spring-boot:run
```

---

## Project Modules

* Authentication
* Users
* Roles
* Services
* Providers
* Provider Applications
* Requests
* Favorites
* Reviews
* Notifications
* Admin Dashboard

---

## Future Improvements

* Real-Time Notifications
* Email Notifications
* Online Payments
* Booking Calendar
* Chat Between User and Provider
* AI-Based Provider Recommendations
* Analytics Dashboard
* Mobile Push Notifications

---

## Author

Mustafa Salah
Backend Developer | Spring Boot Developer
