# GROWWO — Backend Development Tracker

**Project:** GROWWO — Smart Job Search & Resume Platform  
**Responsibility:** Backend Development  
**Current Branch:** `feature/backend-setup`  
**Integration Branch:** `dev`  
**Last Updated:** 2026-12-04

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
| Backend Framework | Spring Boot 4.1.3 |
| Build Tool | Maven |
| Database | PostgreSQL 17 |
| ORM | Spring Data JPA / Hibernate |
| Authentication | Spring Security + JWT (JJWT 0.12.6) |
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
| Backend Proxy | `http://localhost:8080` (proxy verification pending) |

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
| Connection Status | Connected; persistence verified |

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
git commit -m "feat: complete candidate registration backend"
```

**Push backend branch:**

```bash
git push -u origin feature/backend-setup
```

**Important:** Commit messages should describe the changes actually completed. The example above is intended for the candidate registration backend milestone.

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
- [x] Configure database connection in Spring Boot
- [x] Test database connectivity from Spring Boot

**Status:** Connected and tested locally; dedicated application user pending

### Phase 3 — Spring Boot Initialization

- [x] Open Spring Initializr
- [x] Select Maven project
- [x] Select Java 17
- [x] Select compatible Spring Boot 4.1.3 version
- [x] Configure Group: `com.growwoo`
- [x] Configure Artifact: `backend`
- [x] Configure Package: `com.growwoo`
- [x] Add Spring Web dependency
- [x] Add Spring Data JPA dependency
- [x] Add PostgreSQL Driver dependency
- [x] Add Spring Boot DevTools dependency
- [x] Add Spring Security dependency
- [x] Add Validation dependency
- [x] Generate Spring Boot project
- [x] Extract project into existing `backend/` directory
- [x] Verify `pom.xml`
- [x] Configure `application.properties`
- [x] Start Spring Boot server
- [x] Verify server runs on port `8080`
- [x] Test backend REST endpoints

**Status:** Completed (server and REST APIs tested)

### Phase 4 — Backend Package Structure

Backend package organization (exception package remains planned):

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

**Status:** Core packages implemented; centralized exception handling pending

### Phase 5 — Authentication Module

- [x] Design user entity
- [x] Define user roles
- [x] Create user repository
- [x] Create registration DTO
- [x] Create login DTO
- [x] Implement password hashing
- [x] Configure Spring Security
- [x] Implement user registration API
- [x] Implement user login API
- [x] Implement JWT generation
- [x] Implement JWT validation
- [x] Implement protected endpoints
- [ ] Implement logout strategy
- [ ] Plan password recovery functionality
- [x] Test authentication using Postman
- [ ] Integrate authentication with frontend

**Status:** Registration, login and JWT protection tested; frontend integration and account recovery pending

### Phase 6 — Candidate Profile Management

The original six-step registration design was expanded to nine sections in the finalized frontend (UniqueRole branding).

- [x] **Basic Personal Information** — User and CandidateProfile; names, email, password, phone, country, DOB, gender and profile links.
- [x] **Current Address** — CandidateProfile; street, city, state, country, postal code and country code.
- [x] **Education** — Multiple records; qualification, specialization, institution, university, status, dates, grade and address. Date and required-field validation.
- [x] **Work & Internship Experience** — FULL_TIME, INTERNSHIP, BOTH, NONE selection; multiple records, ordered tasks, technologies, purpose, implementation, contribution and results.
- [x] **Projects** — Yes/no selection; multiple projects, purpose, technologies, ordered features, contributions, integrations and at least one valid HTTP(S) link.
- [x] **Skills** — Seven categories; structured skill name, proficiency, usage, recency and optional supporting experience. Duplicate rejection.
- [x] **Work Authorization** — Visa status, work authorization boolean and optional expiry date; one record per profile. Self-reported, not legally verified.
- [x] **Work Preferences** — Target roles, ordered locations, work modes, employment types, salary expectations and availability/custom date; one record per profile.
- [x] **Certifications & Resume Upload** — Optional certifications with create/read/update/delete; optional single resume with upload, replacement, metadata, download and deletion.

- [x] Database persistence and module-level input validation
- [ ] Complete profile preview and final completion validation
- [ ] Editing/deletion for remaining multi-record modules
- [ ] Fresher/no-project success paths and cross-account tests

**Status:** 9/9 planned registration backend sections implemented and locally tested for the agreed save/retrieve scope. Not full end-to-end or production readiness.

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

- [x] Configure backend CORS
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

### Implemented Authentication APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/auth/register` | Register user (201; duplicate 409) |
| POST | `/api/v1/auth/login` | Authenticate and issue JWT (200; invalid credentials 401) |

Password recovery (`/api/v1/auth/forgot-password`) remains planned. All candidate endpoints require Bearer JWT authentication.

### Implemented Candidate APIs

All paths below are relative to `/api/v1/candidate`.

| Method | Path | Purpose |
|---|---|---|
| GET, PUT | `/profile` | Retrieve/update personal information and address |
| GET, POST | `/education` | Retrieve/add education |
| GET, PUT | `/experience/type` | Retrieve/set experience selection |
| GET, POST | `/experience` | Retrieve/add experience |
| GET, PUT | `/projects/selection` | Retrieve/set project selection |
| GET, POST | `/projects` | Retrieve/add projects |
| GET, POST | `/skills` | Retrieve/add structured skills |
| GET, PUT | `/work-authorization` | Retrieve/upsert authorization |
| GET, PUT | `/preferences` | Retrieve/upsert preferences |
| GET, POST | `/certifications` | Retrieve/add certifications |
| PUT, DELETE | `/certifications/{certificationId}` | Update/delete owned certification |
| GET, POST, DELETE | `/resume` | Metadata/upload or replace/delete resume |
| GET | `/resume/download` | Download actual file |

Dates in JSON use ISO YYYY-MM-DD. Resume upload uses multipart/form-data with key `file`; download returns binary data. Other candidate requests use JSON where a body is needed. Earlier candidate API proposals are superseded by these implemented paths.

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

**Note:** Job, generated-resume and application APIs above remain proposed. Candidate and authentication APIs are implemented; exact payloads must be coordinated with the frontend team.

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
2. Use JSON for ordinary API requests and responses; use multipart for resume uploads and binary responses for downloads.
3. Configure CORS for the development frontend origin where necessary.
4. Verify the Vite proxy before integration; backend CORS permits localhost:5173.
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
| By 2026-12-03 | `feature/backend-setup` | Initialized Spring Boot, connected PostgreSQL, implemented JWT authentication and candidate modules | Completed for local MVP scope |
| 2026-12-03 to 2026-12-04 | `feature/backend-setup` | Aligned backend with finalized nine-section registration UI; implemented certifications and resume upload | Completed for planned scope |
| 2026-12-04 | `feature/backend-setup` | Completed 12-stage resume testing and database/storage verification | Passed |
| Pending | `feature/backend-setup` | Update trackers, review changes, commit and push | Pending |
| Pending | `dev` | Review and merge backend; integrate frontend | Pending |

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

### Issue 3 — Missing JWT secret on startup

Resolved by setting `JWT_SECRET` in the backend PowerShell session. Rotating the secret invalidates old tokens; obtain a new token through login. Set `DB_PASSWORD` as well. Never commit actual values.

### Issue 4 — Validation errors returned 401

Permitted internal ERROR dispatch in Spring Security so validation errors can return the intended status while candidate endpoints remain protected.

### Issue 5 — Postman returned 401 after restart

Fresh login and a new Bearer-authenticated request restored access. Exact underlying token failure was not independently diagnosed.

### Issue 6 — Resume multipart key missing

Set Body to form-data, key `file`, type File. Successful PDF upload confirmed after correction.

---

## 10. Pending Tasks — Immediate Priorities

1. Update `BACKEND_TRACK.md` and `PROJECT_TRACK.md`.
2. Review Git diff and ensure no secrets, resume files or unrelated frontend changes are staged.
3. Commit and push `feature/backend-setup`; review and merge into `dev`.
4. Coordinate frontend API payloads, dropdown values, date conversion and password minimum (backend 8 characters; UI previously showed 6).
5. Integrate registration and login, all nine sections and profile preview; test complete registration.
6. Add missing edit/delete operations and final completion validation; test fresher/no-project paths and account isolation.
7. Harden security and deployment: dedicated DB user, migrations instead of ddl-auto=update, sanitized errors, dependency review, malware scanning and storage recovery/concurrency tests.
8. Develop dashboard, job matching, AI resume generation, application tracking and admin portal.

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

**Completed:** Repository and database setup, Spring Boot, JWT authentication, all nine planned candidate registration backend sections and 12 planned resume testing stages.

**In Progress:** Documentation and preparation for Git review and integration.

**Next Milestone:** Commit and merge backend changes, then connect the finalized registration UI to the backend.

**Current Branch:** `feature/backend-setup` (last reported; verify with git branch).

**Merge Target:** `dev`

**Scope:** Local MVP backend, not production-ready. Frontend integration, end-to-end tests and remaining security/CRUD work are pending.

---

## 13. Database and Backend Implementation Inventory

| Entity | Table |
|---|---|
| User | `users` |
| CandidateProfile | `candidate_profiles` |
| Education | `educations` |
| Experience | `experiences` |
| Project | `projects` |
| Skill | `skills` |
| JobPreference | `job_preferences` |
| WorkAuthorization | `work_authorizations` |
| Certification | `certifications` |
| CandidateResume | `candidate_resumes` |

Ordered collection tables: `experience_tasks`, `project_features`, `preferred_locations`, `preferred_work_modes`, `preferred_employment_types`.

Security: BCrypt password hashing, stateless JWT filter, public authentication routes, protected candidate routes, CORS for localhost:5173, internal ERROR dispatcher permitted. Candidate data is resolved from authenticated email; cross-account isolation still needs explicit testing.

Resume storage: Apache Tika format detection, PDF/DOC/DOCX allowed, 5 MB limit, one metadata record per candidate, UUID storage key, actual files under `%USERPROFILE%\growwoo-storage\resumes` in the local environment. No public file path returned. Format detection is not malware scanning.

## 14. Local Testing Report

| Module | Tests completed |
|---|---|
| Authentication/profile | Register/login, authenticated profile save/retrieve, unauthorized rejection |
| Education | Save/retrieve, required fields, date validation, database records |
| Experience | BOTH selection, full-time/internship/current employment, retrieval, invalid input, ordered tasks |
| Projects | Selection, multiple projects, links/features/technology validation, conflict rejection, ordered features |
| Skills | Structured batch save/retrieve, duplicate and invalid category/required field rejection |
| Work authorization | Save/retrieve/update, optional date clearing, invalid input, single record |
| Preferences | Save/retrieve/update, custom date, optional clearing, invalid options, single record |
| Certifications | Empty list, create multiple, retrieve, update, delete, validation and authorization |

### Resume upload — 12/12 planned stages passed

- [x] JWT login
- [x] Retrieve before upload (404)
- [x] PDF upload (200)
- [x] Metadata retrieval
- [x] Download and open PDF
- [x] DOCX replacement (same ID)
- [x] DOC replacement (same ID)
- [x] Reject image and renamed fake PDF (415)
- [x] Reject empty (400) and oversized (413) files
- [x] Reject unauthenticated metadata/download/delete (401)
- [x] Verify database and physical storage; old files removed
- [x] Delete resume; verify 404, zero database rows and empty storage folder

Observed screenshots confirmed PDF (27,378 bytes), DOCX (36,951 bytes), DOC (86,016 bytes), all with ID 1; PostgreSQL showed one latest DOC record and storage showed the matching single UUID file. Other test outcomes, including final deletion, were reported by the developer during guided testing. These are manual local tests, not automated test-suite results.

## 15. Local Startup and Shutdown

From the repository backend directory, in PowerShell:

```powershell
$env:DB_PASSWORD = "YOUR_LOCAL_PASSWORD"
$env:JWT_SECRET = "YOUR_SECURE_EXISTING_SECRET"
.\mvnw.cmd spring-boot:run
```

Use the actual securely stored secret, not the placeholder. A new secret can be generated with a cryptographically secure random generator (64 bytes, Base64); old JWTs then become invalid. Environment variables set this way are session-scoped. `DB_USERNAME` defaults to postgres.

In a separate terminal, from the frontend directory:

```powershell
npm run dev
```

Stop each server using Ctrl+C in its own terminal. Obtain a fresh login token when expired or after secret rotation. Do not commit secrets or sample/private resume storage.

---

*This document will be updated as backend development progresses.*