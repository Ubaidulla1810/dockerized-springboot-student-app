# Student CRUD API (Spring Boot + PostgreSQL + Docker)

Basic backend project for learning Spring Boot, REST APIs, Docker, and PostgreSQL.
Provides CRUD operations for Student entity. Runs locally or with Docker using .env configuration.

---

## TECH USED
- Spring Boot
- Java
- PostgreSQL
- Docker + Docker Compose
- Maven

---

## FEATURES
- Create / Read / Update / Delete students
- PostgreSQL database integration
- Docker-compose support
- .env environment configuration
- Clean structure (Controller → Service → Repository)

---

## PROJECT STRUCTURE
src/main/java/.../controller       → API endpoints
src/main/java/.../service          → Business logic
src/main/java/.../repository       → JPA repository
src/main/resources/                → YML configs
Dockerfile                         → builds app image
docker-compose.yml                 → app + postgres containers
.env                               → actual secret env (ignored)

---

## ENVIRONMENT FILE (create .env)
MY_DB=studentdb
MY_USERNAME=postgres
MY_PASSWORD=yourpassword

---

## RUN LOCALLY (WITHOUT DOCKER)
1. Create DB in Postgres:
   CREATE DATABASE studentdb;

2. Run the application:
   mvn spring-boot:run -Dspring-boot.run.profiles=local

App will run at:
http://localhost:8080/students

---

## RUN WITH DOCKER (RECOMMENDED)
docker compose up --build

App:
http://localhost:8080/students

Postgres:
localhost:5432
Data persists in Docker volume.

---

## REST API ENDPOINTS
POST    /students           → create student
GET     /students           → get all students
GET     /students/id/{id}   → get by id
PUT     /students/id/{id}   → update student
DELETE  /students/id/{id}   → delete student

---

## REQUEST BODY EXAMPLE
{
"name": "khan.dev",
"age": 22
}

---

## CURL EXAMPLES
curl -X POST -H "Content-Type: application/json" -d '{"name":"khan","age":22}' http://localhost:8080/students
curl http://localhost:8080/students
curl http://localhost:8080/students/id/1
curl -X PUT -H "Content-Type: application/json" -d '{"name":"changed","age":30}' http://localhost:8080/students/id/1
curl -X DELETE http://localhost:8080/students/id/1

---



