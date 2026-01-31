# 🚀 Enterprise Job Portal Backend

## Project Overview
A production-grade REST API for a Job Portal system built with **Spring Boot 3**, **MongoDB**, and **Apache Kafka**. The system supports role-based access for Admins, Employers, and Job Seekers, featuring asynchronous notifications and a scalable, microservices-ready architecture.

## Key Features (Evaluation Checklist)
- ✅ **Secure Auth:** Stateless JWT Authentication with BCrypt password hashing
- ✅ **NoSQL Database:** Flexible schema design using **MongoDB** for handling complex job data
- ✅ **Advanced Search:** Custom MongoDB queries to filter jobs by skill, location, and title
- ✅ **Async Notifications:** **Apache Kafka** integration to decouple notification logic from core services
- ✅ **File Upload:** Job seekers can upload PDF/DOCX resumes (Local Storage)
- ✅ **Containerization:** Fully dockerized setup using **Docker Compose** (MongoDB + Kafka + Zookeeper)
- ✅ **API Documentation:** Integrated **Swagger UI** for real-time API testing

## Architecture
- **Controller:** Entry point, handles HTTP requests and validation (`@RestController`)
- **Service:** Contains business logic and transaction management
- **Repository:** Interfaces with MongoDB using `MongoRepository` and `MongoTemplate`
- **Security:** Spring Security Filter Chain intercepts requests to validate JWT Bearer tokens
- **Messaging:** Kafka Producer/Consumer for handling background tasks (application alerts)

## 🛠️ How to Run

### 1. Start Infrastructure (Docker)
This project requires MongoDB and Kafka. Start them using Docker Compose:
```bash
docker-compose up -d


2. Configure Application

Ensure application.properties connects to the Docker containers:

spring.data.mongodb.uri=mongodb://localhost:27017/jobportal_db
spring.kafka.bootstrap-servers=localhost:9092

3. Run the Backend
mvn spring-boot:run

4. Access Swagger UI

👉 URL: http://localhost:8080/swagger-ui/index.html

🧠 API Flow (Viva Prep)

Login: User sends credentials via POST → Server validates using AuthenticationManager → Returns JWT

Authorized Request: Client sends header Authorization: Bearer <token>

Filter: JwtAuthenticationFilter intercepts → Decodes token → Sets SecurityContext

Job Search: Controller → Service → Builds MongoDB Criteria query → Returns results

Application: User applies → Resume saved → Application stored in MongoDB → Kafka event published