# Swimming management system

A web platform for tracking and analysing swimmers' race performance. Coaches can register swimmers, browse and search them on a dashboard, and keep a race history (distance, time, date) for each swimmer.

> Status: in development. Swimetrics is a startup project built by a two-person founding team.

<!-- Add screenshots here once you have them, e.g.
![Dashboard](docs/dashboard.png)
![Swimmer profile](docs/profile.png)
-->

## Features

- **Swimmer management**: add, update, view and delete swimmers (name, team, age, email, phone, specialization, type)
- **Form validation**: required fields and email format are validated server-side
- **Dashboard and search**: list all swimmers and filter them by keyword
- **Swimmer profile**: a dedicated page for each swimmer
- **Race history**: record races per swimmer (distance, time, date) and delete them
- **Split model**: data model for per-race split times (distance, elapsed time, split time); endpoints are not built yet
- **Login**: pages are protected by Spring Security

## Tech stack

| Layer | Technology |
|---|---|
| Language | Java 25 (as set in `pom.xml`) |
| Framework | Spring Boot, Spring MVC |
| Views | Thymeleaf, HTML, CSS |
| Persistence | Spring Data JPA / Hibernate, MySQL |
| Security | Spring Security |
| Validation | Jakarta Bean Validation |

## Architecture

The project follows a layered structure:

```
com.Swimetrics
├── Controller   # request handling (swimmers, race history, login page)
├── Service      # business logic
├── Repo         # Spring Data JPA repositories
├── model        # entities: Swimmer, Race, Split
└── Security     # security configuration
```

Entity relationships: a **Swimmer** has many **Race**s, and a **Race** has many **Split**s.

## Routes

| Method | Path | Description |
|---|---|---|
| GET | `/Swimmers` | Dashboard with all swimmers |
| GET | `/Search?keyword=` | Search swimmers |
| GET | `/form` | New swimmer form |
| POST | `/process` | Validate and save a swimmer |
| GET | `/profile/{id}` | Swimmer profile |
| GET | `/update/{id}` | Edit a swimmer |
| POST | `/delete/{id}` | Delete a swimmer |
| GET | `/History/{id}` | Race history of a swimmer |
| POST | `/History/addRace` | Add a race |
| POST | `/History/deleteRace/{id}` | Delete a race |
| GET | `/showMyLoginPage` | Login page |

## Getting started

### Prerequisites

- JDK matching the version in `pom.xml`
- MySQL 8+

### Setup

1. Create the database:
   ```sql
   CREATE DATABASE swimetrics;
   ```
2. Configure the connection in `src/main/resources/application.properties`. Do **not** commit real credentials; read them from environment variables instead:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/swimetrics
   spring.datasource.username=${DB_USERNAME}
   spring.datasource.password=${DB_PASSWORD}
   spring.security.user.name=${APP_USER}
   spring.security.user.password=${APP_PASSWORD}
   ```
3. Set those environment variables, then run:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Open `http://localhost:8080` and sign in with the `APP_USER` / `APP_PASSWORD` you set. Tables are created automatically (`ddl-auto=update`).

## Known limitations and next steps

- The custom Spring Security configuration (role-based access) is currently commented out, so the app uses Spring Security's default login with a single configured user
- Split times have a data model but no service or endpoints yet
- No automated tests beyond the default context test

## Authors

- **Youssef Wael**, backend developer ([@Jounova1](https://github.com/Jounova1))
