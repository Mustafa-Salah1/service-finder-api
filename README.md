# Service Finder API

A Spring Boot REST API for connecting users with service providers such as electricians, plumbers, technicians, and other professionals.

## Features

### Authentication & Security
- User Registration
- User Login
- JWT Authentication
- Refresh Token Support
- Logout
- Role-Based Access Control (RBAC)

### Roles
- USER
- ADMIN
- PROVIDER (defined for future provider-specific features)

### Service Management
- Create Service
- Get All Services
- Get Service By ID
- Update Service
- Delete Service

### Provider Management
- Create Provider
- Get All Providers
- Get Provider By ID
- Update Provider
- Delete Provider
- Search Providers By City
- Search Providers By Service

### Reviews & Ratings
- Add Review
- Update Review
- Delete Review
- One Review Per User Per Provider
- Calculate Average Rating

### User Features
- Get Current User Profile
- View User Authorities

### Validation & Error Handling
- Bean Validation
- Global Exception Handling
- Custom Exceptions

### Documentation
- Swagger UI Integration

### Pagination
- Paginated Provider Listing

---

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT
- MySQL
- Lombok
- Maven
- Swagger / OpenAPI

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

## API Documentation

After running the application:

```
http://localhost:8080/swagger-ui/index.html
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

## Future Improvements

- Provider Dashboard
- Provider Self Registration
- Booking System
- Favorites System
- Notifications
- AI-Based Provider Recommendations

---

## Author

Mustafa Salah