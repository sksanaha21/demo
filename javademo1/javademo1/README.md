Spring Boot CRUD demo (Javademo1)
================================

This is a minimal Spring Boot CRUD application that demonstrates creating,
reading, updating and deleting a Person entity using Spring Data JPA and an
in-memory H2 database.

Quick commands (Windows PowerShell)

```powershell
cd C:\Users\Lenovo\Downloads\javademo1\javademo1
.\mvnw.cmd -DskipTests package
.\mvnw.cmd spring-boot:run
# or run the jar after packaging:
# java -jar target\javademo1-0.0.1-SNAPSHOT.jar
```

Endpoints

- GET    /api/persons         -> list all persons
- GET    /api/persons/{id}    -> get person by id
- POST   /api/persons         -> create a person (JSON body)
- PUT    /api/persons/{id}    -> update a person (JSON body)
- DELETE /api/persons/{id}    -> delete a person

H2 Console

Open http://localhost:8080/h2-console and use JDBC URL: jdbc:h2:mem:javademo1

