# GROWWO — Backend Development Tracker

**Project:** GROWWO — Smart Job Search & Resume Platform  
**Responsibility:** Backend Development  
**Current Branch:** `feature/backend-setup`  
**Integration Branch:** `dev`  
**Last Updated:** 2026-11-20

---

## 1. Project Overview

GROWWO is a job-searching platform designed for fresh graduates and job seekers.

The platform aims to provide:

- User registration and authentication
- Candidate profile management
- Personalized job recommendations
- AI-powered resume generation based on job descriptions
- Job application tracking
- Job preferences and skill-based matching

### Team Responsibilities

| Component | Responsibility |
|---|---|
| Frontend | Frontend Team |
| Backend | Backend Team |
| Integration | Both Teams |
| GitHub Repository | `RPY09/growwoo` |

---

## 2. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 17 |
| Backend Framework | Spring Boot 3.x (planned) |
| Build Tool | Maven |
| Database | PostgreSQL 17 |
| ORM | Spring Data JPA / Hibernate |
| Authentication | Spring Security + JWT (planned) |
| API Development | REST APIs |
| API Testing | Postman |
| Frontend | React.js + Vite |
| Version Control | Git + GitHub |
| Development IDE | Visual Studio Code |
| Database Management | pgAdmin 4 |

---

## 3. Project Configuration

### Backend Configuration

| Property | Value |
|---|---|
| Backend Directory | `backend/` |
| Backend Port | `8080` |
| API Prefix | `/api/v1/` |
| Base Package | `com.growwoo` |
| Build Tool | Maven |

### Frontend Configuration

| Property | Value |
|---|---|
| Frontend Directory | `frontend/` |
| Frontend Port | `5173` |
| Framework | React + Vite |
| Backend Proxy | `http://localhost:8080` |

### PostgreSQL Configuration

| Property | Value |
|---|---|
| Database System | PostgreSQL |
| Version | 17 |
| Host | `localhost` |
| Port | `5433` |
| Database Name | `growwoo_db` |
| Administrator Username | `postgres` |
| Database Management Tool | pgAdmin 4 |
| Connection Status | Database created; Spring Boot integration pending |

**JDBC Connection URL:**

`jdbc:postgresql://localhost:5433/growwoo_db`

**Security Note:** Database passwords, JWT secrets, and other sensitive credentials must never be committed to GitHub. Use environment variables or local configuration excluded from version control.

---

## 4. Git Branch Management

### Repository

`https://github.com/RPY09/growwoo`

### Branch Structure

- `main` — Stable production-ready code
- `dev` — Shared development and integration branch
- `feature/login` — Frontend authentication feature branch
- `feature/backend-setup` — Backend development branch

### Git Workflow

1. Develop backend features on `feature/backend-setup`.
2. Test all changes locally.
3. Update `BACKEND_TRACK.md`.
4. Commit changes to the backend feature branch.
5. Push the branch to GitHub.
6. Create a pull request targeting `dev`.
7. Merge after review and successful testing.
8. Do not push directly to `main`.

### Git Commands

**Check current branch:**

```bash
git branch
```

**Check modified files:**

```bash
git status
```

**Stage backend changes:**

```bash
git add backend/ BACKEND_TRACK.md
```

**Commit changes:**

```bash
git commit -m "feat: initialize Spring Boot backend"
```

**Push backend branch:**

```bash
git push -u origin feature/backend-setup
```

**Important:** Commit messages should describe the changes actually completed. The example above is intended for the Spring Boot initialization milestone.

---

## 5. Development Progress

### Phase 1 — Repository & Environment Setup

- [x] Clone GROWWO GitHub repository
- [x] Open project in VS Code
- [x] Fetch remote Git branches
- [x] Checkout `dev` branch
- [x] Pull latest changes from `dev`
- [x] Create `feature/backend-setup` branch
- [x] Verify Git working tree
- [x] Review `PROJECT_TRACK.md`
- [x] Inspect existing `backend/` directory
- [x] Create `BACKEND_TRACK.md`
- [x] Update backend development tracker

**Status:** Completed

### Phase 2 — PostgreSQL Database Setup

- [x] Download PostgreSQL 17 installer
- [x] Install PostgreSQL 17
- [x] Install and open pgAdmin 4
- [x] Configure PostgreSQL port `5433`
- [x] Connect PostgreSQL 17 through pgAdmin
- [x] Create database `growwoo_db`
- [x] Verify database in pgAdmin
- [ ] Create a dedicated application database user
- [ ] Configure database connection in Spring Boot
- [ ] Test database connectivity from Spring Boot

**Status:** Database created; backend connection pending

### Phase 3 — Spring Boot Initialization

- [ ] Open Spring Initializr
- [ ] Select Maven project
- [ ] Select Java 17
- [ ] Select compatible Spring Boot 3.x version
- [ ] Configure Group: `com.growwoo`
- [ ] Configure Artifact: `backend`
- [ ] Configure Package: `com.growwoo`
- [ ] Add Spring Web dependency
- [ ] Add Spring Data JPA dependency
- [ ] Add PostgreSQL Driver dependency
- [ ] Add Spring Boot DevTools dependency
- [ ] Add Spring Security dependency
- [ ] Add Validation dependency
- [ ] Generate Spring Boot project
- [ ] Extract project into existing `backend/` directory
- [ ] Verify `pom.xml`
- [ ] Configure `application.properties`
- [ ] Start Spring Boot server
- [ ] Verify server runs on port `8080`
- [ ] Test initial backend endpoint

**Status:** Not started

### Phase 4 — Backend Package Structure

Planned package organization:

```text
backend/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn/
└── src/
    ├── main/
    │   ├── java/com/growwoo/
    │   │   ├── BackendApplication.java
    │   │   ├── config/
    │   │   ├── controller/
    │   │   ├── service/
    │   │   ├── repository/
    │   │   ├── entity/
    │   │   ├── dto/
    │   │   ├── security/
    │   │   └── exception/
    │   └── resources/
    │       └── application.properties
    └── test/
```

**Status:** Planned

### Phase 5 — Authentication Module

- [ ] Design user entity
- [ ] Define user roles
- [ ] Create user repository
- [ ] Create registration DTO
- [ ] Create login DTO
- [ ] Implement password hashing
- [ ] Configure Spring Security
- [ ] Implement user registration API
- [ ] Implement user login API
- [ ] Implement JWT generation
- [ ] Implement JWT validation
- [ ] Implement protected endpoints
- [ ] Implement logout strategy
- [ ] Plan password recovery functionality
- [ ] Test authentication using Postman
- [ ] Integrate authentication with frontend

**Status:** Not started

### Phase 6 — Candidate Profile Management

The frontend includes a six-step candidate registration process.

Backend development will support:

- [ ] Basic personal information
- [ ] City, state, and country details
- [ ] Education information
- [ ] Fresher/experienced candidate selection
- [ ] Work experience details
- [ ] Project information
- [ ] Technical skills
- [ ] Job preferences
- [ ] Complete candidate profile preview
- [ ] Profile updates and editing
- [ ] Database persistence
- [ ] Input validation

**Status:** Not started

### Phase 7 — Job Search & Matching

- [ ] Design job entity
- [ ] Implement job listing APIs
- [ ] Implement job search
- [ ] Implement job filtering
- [ ] Match jobs based on candidate skills
- [ ] Match jobs based on experience
- [ ] Match jobs based on location preferences
- [ ] Match jobs based on preferred roles
- [ ] Implement job recommendation logic
- [ ] Define job data source and freshness checks
- [ ] Prevent duplicate job listings

**Status:** Not started

### Phase 8 — AI Resume Generation

- [ ] Design resume data model
- [ ] Retrieve candidate profile information
- [ ] Accept job description as input
- [ ] Extract relevant job requirements
- [ ] Generate job-specific resume content
- [ ] Preserve accurate candidate qualifications
- [ ] Implement ATS-friendly resume formatting
- [ ] Support PDF resume export
- [ ] Store resume metadata
- [ ] Integrate resume generation with frontend

**Status:** Not started

### Phase 9 — Application Tracking

- [ ] Design job application entity
- [ ] Implement application creation API
- [ ] Implement application history API
- [ ] Implement application status updates
- [ ] Track applied jobs
- [ ] Support application notes
- [ ] Prevent accidental duplicate records
- [ ] Integrate application tracking with frontend

**Status:** Not started

### Phase 10 — Frontend & Backend Integration

- [ ] Configure backend CORS
- [ ] Verify Vite API proxy
- [ ] Connect registration form to backend
- [ ] Connect login form to backend
- [ ] Connect candidate profile forms
- [ ] Connect job listings
- [ ] Connect resume generation
- [ ] Connect application tracking
- [ ] Handle API errors
- [ ] Test authentication and authorization
- [ ] Perform end-to-end testing

**Status:** Not started

---

## 6. API Documentation

All backend endpoints should use the `/api/v1/` prefix.

### Planned Authentication APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/auth/register` | Register a user |
| POST | `/api/v1/auth/login` | Authenticate a user |
| POST | `/api/v1/auth/forgot-password` | Request password recovery |

### Planned Candidate APIs

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/candidates/me` | Get candidate profile |
| PUT | `/api/v1/candidates/me` | Update candidate profile |
| GET | `/api/v1/candidates/me/skills` | Retrieve candidate skills |

### Planned Job APIs

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/jobs` | List jobs |
| GET | `/api/v1/jobs/{id}` | Retrieve job details |
| GET | `/api/v1/jobs/recommendations` | Get personalized jobs |

### Planned Resume APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/resumes/generate` | Generate tailored resume |
| GET | `/api/v1/resumes` | List generated resumes |
| GET | `/api/v1/resumes/{id}` | Retrieve resume |

### Planned Application APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/applications` | Record an application |
| GET | `/api/v1/applications` | Retrieve applications |
| PATCH | `/api/v1/applications/{id}` | Update application status |

**Note:** These endpoints are proposed contracts, not implemented APIs. Final request/response structures must be agreed upon with the frontend team.

---

## 7. Frontend & Backend Communication

### Development Ports

- React frontend: `http://localhost:5173`
- Spring Boot backend: `http://localhost:8080`
- PostgreSQL database: `localhost:5433`

### Request Flow

```text
React Frontend
      |
      | HTTP /api/v1/*
      v
Vite Development Proxy
      |
      v
Spring Boot REST API
      |
      v
Service Layer
      |
      v
Spring Data JPA
      |
      v
PostgreSQL Database
      |
      v
growwoo_db
```

### Integration Guidelines

1. All backend endpoints should start with `/api/`.
2. Use JSON for API requests and responses.
3. Configure CORS for the development frontend origin where necessary.
4. Use the existing Vite proxy for frontend development.
5. Validate user input on the backend.
6. Return appropriate HTTP status codes.
7. Never expose database credentials or authentication secrets.
8. Coordinate API contracts with the frontend team before integration.

---

## 8. Development Activity Log

| Date | Branch | Activity | Status |
|---|---|---|---|
| 2026-11-19 | `dev` | Cloned repository and reviewed frontend structure | Completed |
| 2026-11-19 | `feature/backend-setup` | Created backend development branch | Completed |
| 2026-11-20 | `feature/backend-setup` | Verified Git branch and clean working tree | Completed |
| 2026-11-20 | `feature/backend-setup` | Inspected existing backend folder | Completed |
| 2026-11-20 | `feature/backend-setup` | Created backend tracking document | Completed |
| 2026-11-20 | Local environment | Installed PostgreSQL 17 and pgAdmin 4 | Completed |
| 2026-11-20 | Local environment | Configured PostgreSQL on port 5433 | Completed |
| 2026-11-20 | Local environment | Created `growwoo_db` database | Completed |
| Pending | `feature/backend-setup` | Initialize Spring Boot backend | Not started |
| Pending | `feature/backend-setup` | Connect Spring Boot to PostgreSQL | Not started |

---

## 9. Issues and Resolutions

### Issue 1 — Git Repository Not Found

**Problem:** Git displayed `fatal: not a git repository`.

**Cause:** The terminal was opened in the parent `GROWWO_NEW` directory instead of the cloned `growwoo` repository.

**Resolution:** Navigated into the repository using:

```bash
cd growwoo
```

**Status:** Resolved

### Issue 2 — PostgreSQL Default Port

**Observation:** PostgreSQL 17 installation used port `5433` instead of the usual `5432`.

**Reason:** Another PostgreSQL 16 installation is registered on port `5432`.

**Resolution:** Retained PostgreSQL 17 on port `5433` and documented the connection settings.

**Status:** Resolved

---

## 10. Pending Tasks — Immediate Priorities

1. Generate Spring Boot project using Spring Initializr.
2. Place Spring Boot files inside the existing `backend/` directory.
3. Verify Maven project structure.
4. Configure PostgreSQL connection securely.
5. Start Spring Boot on port `8080`.
6. Create and test the first REST endpoint.
7. Commit the completed backend setup to `feature/backend-setup`.
8. Push the branch to GitHub.
9. Create a pull request into `dev` after testing and review.

---

## 11. Team Collaboration Guidelines

- Backend development takes place in `backend/`.
- Frontend development takes place in `frontend/`.
- Do not modify frontend files without coordination.
- Record backend changes in `BACKEND_TRACK.md`.
- Record major shared milestones in `PROJECT_TRACK.md`.
- Use descriptive Git commit messages.
- Keep feature development separate from `dev`.
- Review and test changes before merging.
- Do not commit passwords, API keys, JWT secrets, or other credentials.

---

## 12. Current Development Status

**Completed:** Repository setup, backend feature branch creation, tracking file creation, PostgreSQL installation, and `growwoo_db` database creation.

**In Progress:** Preparing Spring Boot project initialization.

**Next Milestone:** Generate and run the Spring Boot backend, then establish a working PostgreSQL connection.

**Current Branch:** `feature/backend-setup`

**Merge Target:** `dev`

---

*This document will be updated as backend development progresses.*