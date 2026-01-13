# User Service

User Service is a Spring Boot microservice responsible for managing
user-related data and validating user information for other services.

It acts as a supporting service in a microservices architecture and is
consumed by Order Service using **RestTemplate**.

---

## Tech Stack
- Java
- Spring Boot 2.7.x
- Spring Data JPA
- MySQL
- Eureka Client

---

## Responsibilities
- Manage user data
- Fetch user details by user ID
- Validate user existence for order processing

---

## APIs
- `GET /user?id={userId}`
  - Returns user details
  - Used by Order Service during order placement

---

## Inter-Service Communication
- Exposes REST APIs consumed by **Order Service**
- Registered with Eureka Server for service discovery

---

## Exception Handling
- Custom exceptions for user validation
- Global exception handling using `@RestControllerAdvice`
- Returns meaningful error responses when user is not found

---
## Related Repositories
- Service Registry: https://github.com/sakshi-athare/service-registry
- Product Service: https://github.com/sakshi-athare/product-service
- Order Service: https://github.com/sakshi-athare/order-service


## How to Run
1. Start Eureka Server
2. Start User Service
3. Verify registration in Eureka Dashboard
4. Access APIs using Postman or browser

---

## Future Improvements
- Add validation and pagination
- Secure APIs using Spring Security
- Improve error handling and logging
