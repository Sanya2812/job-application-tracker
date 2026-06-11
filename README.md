# Job Application Tracker

A web app to keep track of job applications — company name, role, status, 
applied date, and notes. Built this as a learning project to practice 
full-stack development with Spring Boot.

## Features

- User registration and login (JWT authentication)
- Add, view, and delete job applications
- Filter applications by status (Applied, Interview, Offered, Rejected)
- Dashboard showing application counts by status

## Tech Stack

**Backend:** Java 17, Spring Boot, Spring Security, Spring Data JPA, MySQL

**Frontend:** HTML, CSS, JavaScript

## How to run

1. Clone the repo
```bash
git clone https://github.com/Sanya2812/job-application-tracker.git
```

2. Create the database in MySQL
```sql
CREATE DATABASE jobtracker_db;
```

3. Update database username/password in `application.properties`

4. Run the project
```bash
./mvnw spring-boot:run
```

5. Open `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and receive JWT token |
| GET | `/api/jobs` | Get all job applications |
| POST | `/api/jobs` | Add a new application |
| GET | `/api/jobs/status/{status}` | Get applications by status |
| DELETE | `/api/jobs/{id}` | Delete an application |

## Author

Sanya — [GitHub](https://github.com/Sanya2812)
