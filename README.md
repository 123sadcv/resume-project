# Resume Builder (Spring Boot + Hibernate + H2)

## What this project contains
- Spring Boot REST API to create, read, update, delete resumes.
- Uses JPA/Hibernate with an embedded H2 database (no MySQL required).
- Simple DTOs and validation-ready structure.
- OpenAPI UI available at `/swagger-ui.html` when running.

## Run
1. Build: `mvn clean package`
2. Run: `java -jar target/resume-builder-0.0.1-SNAPSHOT.jar`
3. Default H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`)
4. OpenAPI UI: `http://localhost:8080/swagger-ui.html`

## Example curl
- Create resume:
  ```
  curl -X POST localhost:8080/api/resumes -H "Content-Type: application/json" -d '{"fullName":"Jyothi Botta","email":"jyothi@example.com","phone":"8121205290","summary":"Java Backend Developer","skills":["Java","Spring Boot","Hibernate"]}'
  ```
- Get all:
  `curl localhost:8080/api/resumes`

## Notes
- This project is configured to use H2 in-memory DB so you don't need MySQL.
- You can switch to MySQL by updating `application.properties` and adding JDBC driver dependency.
