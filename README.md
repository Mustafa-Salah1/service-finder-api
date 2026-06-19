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
* Start Service Jobs
* Complete Service Jobs
* View Reviews
* Update Business Information
* View Availability Status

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
* Check Provider Availability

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
* Select Service Date
* Select Service Time
* Select Estimated Duration
* View My Requests
* Track Request Status

### Provider Side

* View Incoming Requests
* Accept Requests
* Reject Requests
* Start Requests
* Complete Requests
* Manage Customer Requests

### Request Workflow

* Pending
* Accepted
* In Progress
* Completed
* Rejected

---

## Availability & Booking System

* Provider Availability Endpoint
* Busy / Available Status
* Remaining Time Calculation
* Request Time Validation
* Estimated Duration Support
* Prevent Overlapping Bookings
* Time Slot Validation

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

* Firebase Cloud Messaging (FCM)
* User Notifications
* Provider Notifications
* Notification Management
* Request Status Notifications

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
* Firebase Admin SDK

### Architecture

* REST API
* Layered Architecture
* DTO Pattern
* Repository Pattern
* Service Layer Pattern
* JWT Security Architecture

---

## Environment Variables

Create the following environment variables before running the application:

```env
DB_URL=
DB_USERNAME=
DB_PASSWORD=
JWT_SECRET=
FIREBASE_CONFIG=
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
* Availability System
* Booking System
* Favorites
* Reviews
* Notifications
* Admin Dashboard

---

## API Highlights

### Authentication

* JWT Access Token
* Refresh Token
* Protected Endpoints

### Booking

* Date Selection
* Time Selection
* Estimated Duration
* Overlapping Prevention

### Availability

* Check Provider Availability
* Busy Status Detection
* Remaining Time Calculation

### Reviews

* One Review Per User
* Average Rating Calculation
* Provider Review Listing

### Notifications

* FCM Push Notifications
* User Notifications
* Provider Notifications

---

## Development Timeline

This API was designed and implemented over approximately:

**10 Weeks**

Major completed modules:

* Authentication System
* Role Management
* Provider Management
* Service Management
* Provider Applications
* Request Management
* Availability System
* Booking System
* Favorites System
* Reviews System
* Notification System
* Admin Dashboard
* Swagger Documentation

---

## Author

Mustafa Salah

Backend Developer | Spring Boot Developer
