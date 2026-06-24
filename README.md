# Job Portal Backend

A RESTful Job Portal Backend built using Spring Boot, Spring Data JPA, Spring Security, Hibernate, and PostgreSQL. The application allows recruiters to post jobs, candidates to register and apply for jobs, and demonstrates pagination and Spring Security integration.

---

## Features

### Recruiter Management

* Register Recruiter
* View Recruiters

### Candidate Management

* Register Candidate
* View Candidates

### Job Management

* Create Job
* View Jobs
* Paginated Job Listings

### Application Management

* Apply for Jobs
* Track Applications

### Security

* Spring Security Configuration
* Protected Application Structure

### Pagination

* Paginated Job Search Results

---

## Tech Stack

### Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Spring Security
* Hibernate

### Database

* PostgreSQL

### Utilities

* Lombok
* Validation

### Build Tool

* Maven

---

## Project Structure

```text
src/main/java/com/jobportal
│
├── controller
│   ├── RecruiterController.java
│   ├── CandidateController.java
│   ├── JobController.java
│   └── ApplicationController.java
│
├── dto
│   ├── RecruiterRequest.java
│   ├── CandidateRequest.java
│   ├── JobRequest.java
│   └── ApplicationRequest.java
│
├── entity
│   ├── Recruiter.java
│   ├── Candidate.java
│   ├── Job.java
│   ├── Application.java
│   └── Role.java
│
├── repository
│   ├── RecruiterRepository.java
│   ├── CandidateRepository.java
│   ├── JobRepository.java
│   └── ApplicationRepository.java
│
├── service
│   ├── RecruiterService.java
│   ├── CandidateService.java
│   ├── JobService.java
│   └── ApplicationService.java
│
├── config
│   └── SecurityConfig.java
│
└── JobPortalBackendApplication.java
```

---

## Database Design

### recruiters

| Column   |
| -------- |
| id       |
| name     |
| email    |
| password |
| role     |

---

### candidates

| Column   |
| -------- |
| id       |
| name     |
| email    |
| password |
| role     |

---

### jobs

| Column       |
| ------------ |
| id           |
| title        |
| description  |
| location     |
| salary       |
| recruiter_id |

---

### applications

| Column       |
| ------------ |
| id           |
| applied_at   |
| candidate_id |
| job_id       |

---

## Entity Relationships

```text
Recruiter
    │
    └── Jobs

Candidate
    │
    └── Applications

Job
    │
    └── Applications
```

---

## Roles

```java
RECRUITER
CANDIDATE
```

---

## API Endpoints

### Recruiters

#### Create Recruiter

```http
POST /api/recruiters
```

Request

```json
{
  "name":"Tech Corp",
  "email":"hr@techcorp.com",
  "password":"12345"
}
```

---

#### Get Recruiters

```http
GET /api/recruiters
```

---

### Candidates

#### Create Candidate

```http
POST /api/candidates
```

Request

```json
{
  "name":"Aman",
  "email":"aman@gmail.com",
  "password":"12345"
}
```

---

#### Get Candidates

```http
GET /api/candidates
```

---

### Jobs

#### Create Job

```http
POST /api/jobs
```

Request

```json
{
  "title":"Java Backend Developer",
  "description":"Spring Boot Developer",
  "location":"Remote",
  "salary":800000,
  "recruiterId":1
}
```

---

#### Get Jobs

```http
GET /api/jobs
```

---

#### Pagination

```http
GET /api/jobs?page=0&size=5
```

Example

```http
GET /api/jobs?page=0&size=1
```

Response

```json
{
  "content":[
    {
      "id":1,
      "title":"Java Backend Developer"
    }
  ]
}
```

---

### Applications

#### Apply For Job

```http
POST /api/applications
```

Request

```json
{
  "candidateId":1,
  "jobId":1
}
```

Response

```json
{
  "id":1,
  "appliedAt":"2026-06-25T10:00:00"
}
```

---

## Spring Security

### Security Configuration

```java
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                        auth.anyRequest().permitAll())
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
```

---

## Pagination Example

Spring Data JPA Pagination:

```java
Page<Job> getJobs(
        int page,
        int size) {

    return jobRepository.findAll(
            PageRequest.of(page, size)
    );
}
```

---

## PostgreSQL Configuration

### Create Database

```sql
CREATE DATABASE job_portal;
```

### application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/job_portal
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

## Running the Application

### Build

Windows

```powershell
.\mvnw.cmd clean install
```

### Run

Windows

```powershell
.\mvnw.cmd spring-boot:run
```

---

## Sample SQL Data

### Recruiters

```sql
INSERT INTO recruiters(name,email,password,role)
VALUES
('Tech Corp','hr@techcorp.com','12345','RECRUITER');
```

### Candidates

```sql
INSERT INTO candidates(name,email,password,role)
VALUES
('Aman','aman@gmail.com','12345','CANDIDATE');
```

### Jobs

```sql
INSERT INTO jobs(title,description,location,salary,recruiter_id)
VALUES
('Java Backend Developer',
 'Spring Boot Developer',
 'Remote',
 800000,
 1);
```

---

## Verification Queries

```sql
SELECT * FROM recruiters;
SELECT * FROM candidates;
SELECT * FROM jobs;
SELECT * FROM applications;
```

---

## Screenshots

```text
01-create-recruiter.png
02-create-candidate.png
03-create-job.png
04-create-job-2.png
05-pagination.png
06-apply-job.png
07-recruiters-table.png
08-candidates-table.png
09-jobs-table.png
10-applications-table.png
```

---

## Skills Demonstrated

* Spring Boot REST APIs
* PostgreSQL
* Spring Security
* Spring Data JPA
* Hibernate ORM
* Pagination
* DTO Pattern
* Service Layer Architecture
* Repository Pattern
* Recruiter Management
* Candidate Management
* Job Management
* Application Tracking
* Maven

---

## What I Learned

* Spring Security Basics
* Role-Based System Design
* Pagination with Spring Data JPA
* Recruiter and Candidate Workflows
* Entity Relationships
* REST API Development
* PostgreSQL Integration
* Spring Boot Project Structure

---

## Author

**Aman**

Java Backend Developer

Spring Boot | PostgreSQL | Spring Security | REST APIs
