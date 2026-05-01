# JobApp

A simple Spring Boot job posting application with a MySQL backend. The app serves static HTML pages for the UI and exposes backend endpoints to create, list, and delete job posts.

## Tech Stack

- Java 21
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- MySQL
- Maven

## Features

- View the home page
- Open a page to add a job post
- View all job posts
- Create a job post
- Delete a job post

## Project Structure

```text
src/main/java/com/biki/JobApp
src/main/resources/static
src/main/resources/application.properties
pom.xml
```

## Prerequisites

- Java 21
- Maven
- MySQL running locally on port `3306`

## Database Setup

Create a MySQL database named `job_db`.

Current application config expects:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_db
spring.datasource.username=root
spring.datasource.password=your_password
```

Before committing publicly, update `src/main/resources/application.properties` so it does not contain a real password.

## Run the Application

Using Maven wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Or with Maven installed:

```powershell
mvn spring-boot:run
```

## Open in Browser

After the app starts, open:

- `http://localhost:8080/`
- `http://localhost:8080/home`
- `http://localhost:8080/jobs`
- `http://localhost:8080/add`

## API Endpoints

- `GET /` -> redirects to `home.html`
- `GET /home` -> redirects to `home.html`
- `GET /jobs` -> redirects to `viewalljobs.html`
- `GET /add` -> redirects to `addjob.html`
- `POST /handleForm` -> creates a job post
- `GET /viewalljobs` -> returns all job posts
- `DELETE /deleteJob/{postId}` -> deletes a job post by ID

## Example JobPost Payload

```json
{
  "postId": 1,
  "postProfile": "Java Developer",
  "postDesc": "Build and maintain Java-based applications",
  "reqExperience": 3,
  "postTechStack": ["Java", "Spring Boot", "Hibernate", "MySQL"]
}
```

## Test

```powershell
.\mvnw.cmd test
```

## Notes

- Static pages are located in `src/main/resources/static`.
- JPA schema generation is enabled with `spring.jpa.hibernate.ddl-auto=update`.
- SQL logging is enabled in the current configuration.
