cat > README.md <<'EOF'
# Habit Tracker (Spring Boot + MySQL)

Simple Spring Boot CRUD API for a **Habit** entity.

## Stack
- Spring Boot 3
- Spring Web, Spring Data JPA, MySQL Driver
- MySQL 8.4 (local)
- Maven

## Run
1) Start MySQL and create schema/user:
```sql
CREATE DATABASE IF NOT EXISTS habitsdb;
CREATE USER IF NOT EXISTS 'habit'@'localhost' IDENTIFIED BY 'habitpw';
GRANT ALL PRIVILEGES ON habitsdb.* TO 'habit'@'localhost';
FLUSH PRIVILEGES;
```
2) Configure src/main/resources/application.properties (already included):
```sql
spring.datasource.url=jdbc:mysql://localhost:3306/habitsdb
spring.datasource.username=habit
spring.datasource.password=habitpw
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
server.port=8080
```
3) Start:
```bash
mvn spring-boot:run
```

## Endpoints
* POST /api/habits (create)
* GET /api/habits (list)
* GET /api/habits/{id} (get one)
* PUT /api/habits/{id} (update)
* DELETE /api/habits/{id} (delete)

## Sample cURL
```bash
curl -X POST http://localhost:8080/api/habits \
  -H "Content-Type: application/json" \
  -d '{"title":"Water Intake","description":"Drink 8 cups","completed":false}'
curl http://localhost:8080/api/habits
```

## Postman Screenshots
See /docs for screenshots of POST/GET/PUT/DELETE

## Author: Keira Hancock - SD-13# HabitTracker
# HabitTracker
# HabitTracker2
