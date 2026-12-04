# Project Track & Integration Guide

Welcome to **GrowWoo**! This document maintains a running record of changes made to the repository, project conventions, development progress, and instructions for team members on how frontend and backend connect.

**Repository:** https://github.com/RPY09/growwoo  
**Platform Name:** GrowWoo  
**Frontend Branding:** UniqueRole  
**Last Updated:** 2026-12-04  
**Integration Branch:** `dev`  
**Backend Development Branch:** `feature/backend-setup`

---

## 1. Project Overview & Tech Stack

GrowWoo is a smart job-search and resume-generation platform designed for fresh graduates and job seekers.

### Core Platform Features

- Candidate registration and authentication
- Comprehensive candidate profile management
- Personalized job recommendations
- Skill-based job matching
- AI-powered job-specific resume generation
- Job application tracking
- Career preferences management
- Certifications and existing resume management

### Technology Stack

| Component | Technology | Directory / Port | Responsible |
| :--- | :--- | :--- | :--- |
| Frontend | React.js + Vite | `frontend/` — 5173 | Frontend Team |
| Backend | Java 17 + Spring Boot 4.1.3 | `backend/` — 8080 | Backend Team |
| Database | PostgreSQL 17 | Port 5433 | Backend Team |
| ORM | Spring Data JPA / Hibernate | Backend | Backend Team |
| Authentication | Spring Security + JWT | Backend | Backend Team |
| Password Security | BCrypt | Backend | Backend Team |
| Build Tool | Maven | Backend | Backend Team |
| File Type Detection | Apache Tika | Backend | Backend Team |
| Resume Storage | Private Local File Storage | Outside Repository | Backend Team |
| API Testing | Postman | Local Environment | Backend Team |
| Database Management | pgAdmin 4 | Local Environment | Backend Team |
| Version Control | Git + GitHub | Repository | Whole Team |
| Integration Branch | `dev` | Repository | Whole Team |

---

## 2. Activity & Progress Log

| Date | Author | Branch | Description |
| :--- | :--- | :--- | :--- |
| 2026-12-04 | Backend Team | `feature/backend-setup` | Completed Resume Upload module supporting PDF, DOCX and DOC files, authenticated upload, replacement, metadata retrieval, download and deletion. Implemented Apache Tika file-type detection, 5 MB file-size restriction, private file storage and PostgreSQL metadata persistence. Completed all 12 planned manual testing stages. |
| 2026-12-04 | Backend Team | `feature/backend-setup` | Completed the planned backend implementation of all nine candidate registration sections. Updated backend development documentation in `BACKEND_TRACK.md`. |
| 2026-12-03 to 2026-12-04 | Backend Team | `feature/backend-setup` | Implemented Certifications module with create, retrieve, update and delete APIs, input validation and candidate ownership restrictions. |
| 2026-12-03 | Backend Team | `feature/backend-setup` | Updated Work Preferences module to support target job roles, multiple preferred locations, work arrangements, employment types, salary expectations, availability and custom joining dates. |
| 2026-12-03 | Backend Team | `feature/backend-setup` | Implemented Work Authorization module supporting visa status, work authorization status and optional visa expiry date. |
| 2026-12-03 | Backend Team | `feature/backend-setup` | Redesigned Skills module to support seven skill categories, proficiency, usage context, recency and supporting project or experience details. Added duplicate skill validation. |
| 2026-12-03 | Backend Team | `feature/backend-setup` | Redesigned Projects module to support conditional project selection, multiple projects, structured technologies, dynamic project features, individual contributions, integrations and project links. |
| 2026-12-03 | Backend Team | `feature/backend-setup` | Redesigned Work and Internship Experience module to support conditional experience types, multiple experience records, dynamic tasks and structured reflection prompts. |
| 2026-12-03 | Backend Team | `feature/backend-setup` | Updated Candidate Profile and Education modules to align with the finalized UniqueRole registration specification. Added personal information, current address, education dates, university, academic status and institution address. |
| 2026-12-03 | Repo Admin | `dev` | Upgraded Candidate Registration to full UniqueRole specification (`feature/uniquerole-register` merged into `dev`): Country Get Started (`IN`/`US` dynamic phone codes, date formats, US-only Address & Work Authorization, market currency), conditional Experience (with 6 structured reflection prompts) & conditional Projects, categorized Skills builder, multi-select checkbox dropdowns for Work Arrangement & Employment Type, Certifications & Resume Upload, red `*` required indicators & validation, Topmate specialist booking / Subscription Plans flow, and dev-only review bypass toolbar (`import.meta.env.DEV`). |
| 2026-11-20 to 2026-12-03 | Backend Team | `feature/backend-setup` | Initialized Spring Boot backend, established PostgreSQL connectivity, implemented user registration and login, configured Spring Security and JWT authentication, and developed initial candidate profile APIs. |
| 2026-11-20 | Backend Team | `feature/backend-setup` | Installed PostgreSQL 17 and pgAdmin 4, configured PostgreSQL on port 5433, created `growwoo_db` and established backend development tracking. |
| 2026-11-19 | Backend Team | `feature/backend-setup` | Created backend development branch from `dev` and prepared the local development environment. |
| 2026-11-19 | Repo Admin | `dev` | Merged Login and Register authentication features into `dev`: full-screen split Login page (pill inputs, forgot password recovery flow, social sign-in) and comprehensive 6-step Candidate Registration Stepper (Basic Info with City/State/Country, Education, conditional Fresher/Experience toggle, Detailed Projects, Skills, Preferences, Full Profile Preview & inline section editing). |
| 2026-11-19 | Repo Admin | `feature/login` | Created `feature/login` branch, established centralized CSS design system tokens in `frontend/src/index.css` (headings, fonts, colors, buttons, inputs), installed `lucide-react`, and built the responsive Login page (`frontend/src/pages/Login.jsx`). |
| 2026-11-19 | Repo Admin | `dev` | Added `PROJECT_TRACK.md` (onboarding & API integration contract) and configured Vite proxy in `frontend/vite.config.js` to route `/api` calls to Spring Boot (`:8080`). |
| 2026-11-19 | Repo Admin | `dev` | Initialized monorepo structure: scaffolded React (Vite) app in `frontend/`, reserved `backend/` with `.gitkeep`, set up root `.gitignore` and `README.md`, created and pushed `dev` branch to remote. |

*Please append a new row above whenever a major milestone or feature is completed.*

---

## 3. Current Project Development Status

### 3.1 Frontend Development

| Feature | Status |
| :--- | :--- |
| Landing Page | Designed |
| Login Page | Designed |
| Candidate Registration | Designed |
| Country Selection | Designed |
| Dynamic Country-Based Registration | Designed |
| Profile Preview | Designed |
| Registration Validation | Implemented in UI |
| Certifications and Resume Upload UI | Designed |
| Subscription Plans UI | Designed |
| Specialist Booking Flow | Designed |
| Authentication API Integration | Pending Verification |
| Candidate Registration API Integration | Pending |
| Candidate Dashboard | Pending |
| Job Search and Recommendations | Pending |
| AI Resume Generation | Pending |
| Application Tracking | Pending |
| Admin Portal | Pending |

### 3.2 Backend Development

| Feature | Status |
| :--- | :--- |
| Spring Boot Initialization | Completed |
| PostgreSQL Configuration | Completed |
| Database Connectivity | Completed |
| Backend Package Structure | Completed |
| User Registration | Completed |
| User Login | Completed |
| JWT Authentication | Completed |
| Password Encryption | Completed |
| Candidate Profile Management | Completed for Planned Scope |
| Education Management | Completed for Planned Scope |
| Experience Management | Completed for Planned Scope |
| Projects Management | Completed for Planned Scope |
| Skills Management | Completed for Planned Scope |
| Work Authorization | Completed for Planned Scope |
| Work Preferences | Completed for Planned Scope |
| Certifications Management | Completed |
| Resume Upload and Management | Completed |
| Job Search and Matching | Pending |
| AI Resume Generation | Pending |
| Application Tracking | Pending |
| Admin APIs | Pending |

---

## 4. Candidate Registration Development

The finalized UniqueRole candidate registration flow consists of nine sections.

| Step | Registration Section | Frontend | Backend | Integration |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Basic Personal Information | Designed | Completed | Pending |
| 2 | Current Address | Designed | Completed | Pending |
| 3 | Education | Designed | Completed | Pending |
| 4 | Work & Internship Experience | Designed | Completed | Pending |
| 5 | Projects | Designed | Completed | Pending |
| 6 | Skills | Designed | Completed | Pending |
| 7 | Work Authorization | Designed | Completed | Pending |
| 8 | Work Preferences | Designed | Completed | Pending |
| 9 | Certifications & Resume Upload | Designed | Completed | Pending |

**Registration Backend Progress:** 9/9 planned sections completed (100%).

This percentage represents the planned backend implementation scope, not overall project completion or production readiness.

### 4.1 Basic Personal Information

Implemented support for:

- Full name
- First name
- Last name
- Email
- Secure password
- Mobile number
- Country code
- Country
- Date of birth
- Gender
- LinkedIn URL
- GitHub URL
- Portfolio URL

### 4.2 Current Address

Implemented support for:

- Street address
- City
- State
- Country
- ZIP / Postal code

Personal information and current address are managed through the Candidate Profile module.

### 4.3 Education

Implemented support for:

- Multiple education records
- Degree or qualification
- Specialization
- Institution
- University or board
- Current academic status
- Start date
- Completion date
- Graduation year
- CGPA or percentage
- Grade type
- Institution address
- Additional academic history

### 4.4 Work & Internship Experience

Implemented support for:

- Full-time experience
- Internship experience
- Both full-time and internship experience
- No experience selection
- Multiple experience records
- Company name
- Job title
- Employment type
- Start and end dates
- Currently working status
- Role purpose
- Dynamic work tasks
- Technologies used
- Implementation approach
- Individual contribution
- Work results

### 4.5 Projects

Implemented support for:

- Project availability selection
- Multiple projects
- Project name
- Project type
- Project purpose and problem statement
- Programming languages
- Frameworks
- Databases
- Tools and libraries
- Dynamic project features
- Individual contributions
- Integrations
- GitHub URL
- Live project URL
- Documentation or demonstration URL

### 4.6 Skills

Implemented seven skill categories:

1. Programming Languages
2. Frameworks
3. Databases
4. Cloud
5. Development Tools
6. Data Tools
7. Other Skills

Each skill supports:

- Skill name
- Category
- Proficiency
- Where the skill was used
- How recently the skill was used
- Supporting project or experience

Duplicate skill validation is implemented in the backend.

### 4.7 Work Authorization

Implemented support for:

- Visa status
- Work authorization status
- Optional visa expiry date

Work authorization information is self-reported by the candidate.

Country-specific display and applicability must be coordinated during frontend integration.

### 4.8 Work Preferences

Implemented support for:

- Preferred job roles
- Multiple preferred locations
- Preferred work arrangements
- Preferred employment types
- Optional salary expectations
- Availability
- Custom available start date

Supported work arrangements:

- Remote
- Hybrid
- On-site
- No preference

Supported employment types:

- Full-time
- Internship
- Contract
- Apprenticeship

### 4.9 Certifications & Resume Upload

Certifications support:

- Multiple certification records
- Certification name
- Issuing organisation
- Optional issue date
- Optional credential URL
- Create certification
- Retrieve certifications
- Update certification
- Delete certification

Resume management supports:

- Optional existing resume upload
- PDF format
- DOCX format
- DOC format
- Maximum file size of 5 MB
- File-type detection using Apache Tika
- Private local file storage
- UUID-based storage filenames
- PostgreSQL metadata storage
- Resume replacement
- Resume metadata retrieval
- Authenticated resume download
- Resume deletion
- Automatic cleanup of replaced and deleted files

Only one existing resume is maintained per candidate.

---

## 5. Backend Developer Guide

### Step 1: Clone the Repository

For new team members:

```bash
git clone https://github.com/RPY09/growwoo.git
cd growwoo
git checkout dev
git pull origin dev
```

The completed registration backend changes currently reside on `feature/backend-setup` until they are merged into `dev`.

### Step 2: Required Software

- Java Development Kit 17
- PostgreSQL 17
- pgAdmin 4
- Visual Studio Code or IntelliJ IDEA
- Git
- Postman
- Node.js and npm for frontend development

The backend includes Maven Wrapper, so a separate Maven installation is not required.

### Step 3: Database Configuration

Create a PostgreSQL database with the following configuration:

| Property | Value |
| :--- | :--- |
| Database System | PostgreSQL |
| Version | 17 |
| Host | localhost |
| Port | 5433 |
| Database Name | growwoo_db |
| Default Local Username | postgres |

JDBC URL:

```text
jdbc:postgresql://localhost:5433/growwoo_db
```

The PostgreSQL service must be running before starting the backend.

### Step 4: Configure Environment Variables

Open a PowerShell terminal.

```powershell
$env:DB_PASSWORD = "YOUR_POSTGRESQL_PASSWORD"
```

Optional database username:

```powershell
$env:DB_USERNAME = "postgres"
```

Configure the JWT secret:

```powershell
$bytes = New-Object byte[] 64
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
$rng.Dispose()
```

The generated secret is suitable for local development.

If a previously generated secret has been securely saved, reuse it instead of generating a new one.

Changing the JWT secret invalidates previously issued authentication tokens.

Never commit actual database passwords or JWT secrets to GitHub.

### Step 5: Start the Backend

Navigate to the backend directory:

```powershell
cd backend
```

Start Spring Boot:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend URL:

```text
http://localhost:8080
```

Expected startup messages:

```text
Tomcat started on port 8080
Started BackendApplication
```

### Step 6: Start the Frontend

Open a separate terminal from the repository root.

```bash
cd frontend
npm install
npm run dev
```

Frontend URL:

```text
http://localhost:5173
```

Run `npm install` when setting up the project or when dependencies change.

### Step 7: Stop the Servers

Press `Ctrl + C` in the respective frontend and backend terminals.

Environment variables configured through `$env:` are specific to the PowerShell process and may need to be configured again when opening a new terminal.

---

## 6. Project Folder Structure

```text
growwoo/
├── frontend/
│   ├── src/
│   │   ├── pages/
│   │   ├── App.jsx
│   │   ├── index.css
│   │   └── main.jsx
│   ├── package.json
│   └── vite.config.js
│
├── backend/
│   ├── .mvn/
│   ├── mvnw
│   ├── mvnw.cmd
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/growwoo/
│       │   │   ├── BackendApplication.java
│       │   │   ├── config/
│       │   │   ├── controller/
│       │   │   ├── service/
│       │   │   ├── repository/
│       │   │   ├── entity/
│       │   │   ├── dto/
│       │   │   └── security/
│       │   └── resources/
│       │       └── application.properties
│       └── test/
│
├── BACKEND_TRACK.md
├── PROJECT_TRACK.md
├── README.md
└── .gitignore
```

This is a simplified project structure showing the main development directories.

---

## 7. Database Structure

The current backend uses the following 14 PostgreSQL tables.

| Table | Purpose |
| :--- | :--- |
| users | User accounts and authentication |
| candidate_profiles | Candidate personal information and address |
| educations | Candidate education records |
| experiences | Work and internship experience |
| experience_tasks | Dynamic experience tasks |
| projects | Candidate project records |
| project_features | Dynamic project features |
| skills | Categorized candidate skills |
| work_authorizations | Visa and work authorization details |
| job_preferences | Candidate work preferences |
| preferred_locations | Multiple preferred locations |
| preferred_work_modes | Multiple preferred work arrangements |
| preferred_employment_types | Multiple preferred employment types |
| certifications | Candidate certification records |

Additional table for resume management:

| Table | Purpose |
| :--- | :--- |
| candidate_resumes | Existing resume metadata |

**Total documented database tables:** 15.

### Entity Relationships

```text
User
  |
  | One-to-One
  |
CandidateProfile
  |
  |--- Education (One-to-Many)
  |
  |--- Experience (One-to-Many)
  |      |--- Experience Tasks
  |
  |--- Project (One-to-Many)
  |      |--- Project Features
  |
  |--- Skill (One-to-Many)
  |
  |--- WorkAuthorization (One-to-One)
  |
  |--- JobPreference (One-to-One)
  |      |--- Preferred Locations
  |      |--- Preferred Work Modes
  |      |--- Preferred Employment Types
  |
  |--- Certification (One-to-Many)
  |
  |--- CandidateResume (One-to-One)
```

Hibernate currently manages schema updates using `spring.jpa.hibernate.ddl-auto=update` for local development.

A database migration strategy should be introduced before production deployment.

---

## 8. Frontend & Backend Connection — API Contract

### 8.1 Endpoint Standard

All implemented backend REST endpoints use the following prefix:

```text
/api/v1/
```

Backend base URL:

```text
http://localhost:8080
```

### 8.2 Authentication APIs

| Method | Endpoint | Authentication | Status |
| :--- | :--- | :--- | :--- |
| POST | `/api/v1/auth/register` | Not Required | Implemented |
| POST | `/api/v1/auth/login` | Not Required | Implemented |

Registration request example:

```json
{
    "fullName": "Rahul Kumar",
    "email": "rahul@example.com",
    "password": "SamplePassword123"
}
```

Login request example:

```json
{
    "email": "rahul@example.com",
    "password": "SamplePassword123"
}
```

Successful login returns a JWT token.

The frontend must include the token in protected API requests:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

### 8.3 Candidate Profile APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| GET | `/api/v1/candidate/profile` | Retrieve candidate profile |
| PUT | `/api/v1/candidate/profile` | Save or update candidate profile |

### 8.4 Education APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| POST | `/api/v1/candidate/education` | Add education record |
| GET | `/api/v1/candidate/education` | Retrieve education records |

### 8.5 Experience APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| PUT | `/api/v1/candidate/experience/type` | Save experience selection |
| GET | `/api/v1/candidate/experience/type` | Retrieve experience selection |
| POST | `/api/v1/candidate/experience` | Add experience record |
| GET | `/api/v1/candidate/experience` | Retrieve experience records |

Supported experience selection values:

```text
FULL_TIME
INTERNSHIP
BOTH
NONE
```

### 8.6 Project APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| PUT | `/api/v1/candidate/projects/selection` | Save project availability |
| GET | `/api/v1/candidate/projects/selection` | Retrieve project availability |
| POST | `/api/v1/candidate/projects` | Add project |
| GET | `/api/v1/candidate/projects` | Retrieve projects |

### 8.7 Skills APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| POST | `/api/v1/candidate/skills` | Save multiple skills |
| GET | `/api/v1/candidate/skills` | Retrieve candidate skills |

### 8.8 Work Authorization APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| PUT | `/api/v1/candidate/work-authorization` | Save or update work authorization |
| GET | `/api/v1/candidate/work-authorization` | Retrieve work authorization |

### 8.9 Work Preferences APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| PUT | `/api/v1/candidate/preferences` | Save or update work preferences |
| GET | `/api/v1/candidate/preferences` | Retrieve work preferences |

### 8.10 Certification APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| POST | `/api/v1/candidate/certifications` | Add certification |
| GET | `/api/v1/candidate/certifications` | Retrieve certifications |
| PUT | `/api/v1/candidate/certifications/{certificationId}` | Update certification |
| DELETE | `/api/v1/candidate/certifications/{certificationId}` | Delete certification |

### 8.11 Resume Upload APIs

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| POST | `/api/v1/candidate/resume` | Upload or replace resume |
| GET | `/api/v1/candidate/resume` | Retrieve resume metadata |
| GET | `/api/v1/candidate/resume/download` | Download resume |
| DELETE | `/api/v1/candidate/resume` | Delete resume |

Resume upload request format:

```text
Content-Type: multipart/form-data

Key: file
Type: File
Value: Candidate resume
```

Supported file types:

```text
.pdf
.docx
.doc
```

Maximum file size:

```text
5 MB
```

All candidate APIs require JWT authentication.

Detailed backend implementation and testing history are maintained in `BACKEND_TRACK.md`.

---

## 9. Resume Storage Architecture

Uploaded resume files are stored outside the Git repository.

Default local storage directory:

```text
%USERPROFILE%\growwoo-storage\resumes
```

PostgreSQL stores the following resume metadata:

- Resume ID
- Candidate profile ID
- Original filename
- Content type
- File size
- Generated storage key
- Upload timestamp

### Resume Upload Flow

```text
React Frontend / Postman
          |
          v
Spring Security + JWT
          |
          v
ResumeController
          |
          v
ResumeService
          |
          v
File Validation + Apache Tika
          |
          +---------------------+
          |                     |
          v                     v
PostgreSQL Metadata       Private File Storage
```

### Resume Storage Rules

- Only authenticated candidates can manage their own resumes.
- One existing resume is maintained per candidate.
- Original filenames are not used as physical storage paths.
- Uploading a new resume replaces the existing resume.
- Replaced physical files are automatically removed.
- Deleting a resume removes its metadata and physical file.
- Storage keys and physical file paths are not exposed through API responses.
- Uploaded files must not be committed to GitHub.
- Production storage, malware scanning and backup strategies remain pending.

---

## 10. Backend Security Configuration

Implemented security features:

- Spring Security
- JWT-based stateless authentication
- BCrypt password hashing
- JWT validation for protected endpoints
- Candidate-specific data retrieval
- Backend input validation
- File format validation
- File size restrictions
- Private resume storage
- Authenticated resume downloads
- Development CORS configuration

### Public Authentication Endpoints

```text
/api/v1/auth/**
```

### Protected Candidate Endpoints

```text
/api/v1/candidate/**
```

### Standard HTTP Status Codes

| Status Code | Meaning |
| :--- | :--- |
| 200 | Successful request |
| 201 | Resource created |
| 400 | Invalid request or validation failure |
| 401 | Unauthorized access |
| 404 | Resource not found |
| 409 | Duplicate record or conflicting request |
| 413 | Uploaded file exceeds size limit |
| 415 | Unsupported file format |

### Security Improvements Pending

- Password recovery backend
- Social authentication backend
- Email verification
- Token refresh strategy
- Token revocation or logout strategy
- Rate limiting
- Cross-account authorization testing
- Production exception handling
- Removal of sensitive error stack traces
- Malware scanning for uploaded files
- Dedicated database application user
- Production secret management

---

## 11. Frontend & Backend Integration Guidelines

### 11.1 CORS Configuration

The backend currently configures CORS through Spring Security.

Allowed development frontend origin:

```text
http://localhost:5173
```

Supported HTTP methods:

```text
GET
POST
PUT
PATCH
DELETE
OPTIONS
```

Required request headers include:

```text
Authorization
Content-Type
```

Do not introduce conflicting CORS configurations without coordinating with the backend team.

### 11.2 Vite Development Proxy

The React application's `vite.config.js` is configured to proxy `/api` requests to the Spring Boot backend.

```javascript
server: {
  port: 5173,
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true
    }
  }
}
```

Frontend developers should use relative API URLs.

Example:

```javascript
fetch("/api/v1/candidate/profile");
```

### 11.3 Authenticated API Request

Example using a JWT token:

```javascript
const response = await fetch("/api/v1/candidate/profile", {
  method: "GET",
  headers: {
    Authorization: `Bearer ${token}`
  }
});

const data = await response.json();
```

The final token storage and session management strategy must be agreed upon during authentication integration.

### 11.4 Resume Upload Integration

```javascript
const formData = new FormData();

formData.append("file", selectedFile);

const response = await fetch("/api/v1/candidate/resume", {
  method: "POST",
  headers: {
    Authorization: `Bearer ${token}`
  },
  body: formData
});

const data = await response.json();
```

Do not manually set the multipart `Content-Type` header. The browser automatically generates the required boundary.

### 11.5 Date Format

The backend expects dates in ISO format:

```text
YYYY-MM-DD
```

The frontend may display dates according to the selected country:

```text
India: DD/MM/YYYY
USA: MM/DD/YYYY
```

Frontend developers must convert displayed dates into ISO format before sending API requests.

### 11.6 Integration Rules

- Use the implemented `/api/v1/` endpoints.
- Include JWT authentication for protected APIs.
- Match frontend field names with backend request DTOs.
- Convert dates to the required backend format.
- Use JSON for normal API requests.
- Use multipart form-data for resume uploads.
- Handle loading, success and error states.
- Prevent accidental duplicate submissions.
- Display meaningful backend validation errors.
- Coordinate country-specific registration requirements.
- Align frontend and backend password validation.
- Ensure the development-only validation bypass is unavailable in production.
- Do not modify existing API contracts without team coordination.

---

## 12. Testing & Quality Assurance

### 12.1 Backend Testing Status

| Module | Manual Testing Status |
| :--- | :--- |
| User Registration | Passed |
| User Login | Passed |
| JWT Authentication | Passed |
| Candidate Profile | Passed |
| Education | Passed for Tested Scenarios |
| Work & Internship Experience | Passed for Tested Scenarios |
| Projects | Passed for Tested Scenarios |
| Skills | Passed for Tested Scenarios |
| Work Authorization | Passed for Tested Scenarios |
| Work Preferences | Passed for Tested Scenarios |
| Certifications | Passed for Tested Scenarios |
| Resume Upload | Passed All Planned Testing Stages |

### 12.2 Resume Upload Testing

- [x] Obtain fresh JWT token
- [x] Retrieve resume before upload
- [x] Upload PDF resume
- [x] Retrieve resume metadata
- [x] Download resume
- [x] Replace PDF with DOCX resume
- [x] Replace DOCX with DOC resume
- [x] Reject unsupported file formats
- [x] Reject fake PDF files
- [x] Reject empty files
- [x] Reject files exceeding 5 MB
- [x] Verify unauthorized access restrictions
- [x] Verify PostgreSQL metadata
- [x] Verify physical file storage
- [x] Verify replaced file cleanup
- [x] Delete resume
- [x] Verify database and physical file deletion

**Status:** All 12 planned Resume Upload testing stages completed.

These results are based on manual Postman testing, pgAdmin verification, physical file inspection and developer confirmations.

### 12.3 Additional Testing Pending

- [ ] Fresh candidate registration from frontend
- [ ] India-based registration flow
- [ ] USA-based registration flow
- [ ] Fresher registration without experience
- [ ] Candidate registration without projects
- [ ] Candidate registration without certifications
- [ ] Candidate registration without resume
- [ ] Multiple education records through frontend
- [ ] Multiple experience records through frontend
- [ ] Multiple project records through frontend
- [ ] Profile editing and deletion scenarios
- [ ] Cross-account authorization testing
- [ ] Registration completion validation
- [ ] Authentication expiry handling
- [ ] Automated unit tests
- [ ] Automated integration tests
- [ ] End-to-end testing

---

## 13. Development Roadmap & Milestones

### Milestone 1 — Repository and Development Environment

- [x] GitHub repository setup
- [x] Frontend initialization
- [x] Backend initialization
- [x] PostgreSQL configuration
- [x] Database connectivity
- [x] Development documentation

**Status:** Completed

### Milestone 2 — Authentication

- [x] Login UI
- [x] Registration UI
- [x] User registration API
- [x] User login API
- [x] Password hashing
- [x] JWT generation
- [x] JWT validation
- [ ] Verify frontend authentication integration
- [ ] Password recovery backend
- [ ] Social authentication backend

**Status:** Core backend authentication completed; remaining integration and authentication features pending.

### Milestone 3 — Candidate Registration

- [x] Finalize registration UI
- [x] Basic personal information backend
- [x] Current address backend
- [x] Education backend
- [x] Work and internship experience backend
- [x] Projects backend
- [x] Skills backend
- [x] Work authorization backend
- [x] Work preferences backend
- [x] Certifications backend
- [x] Resume upload backend
- [x] Planned manual backend testing
- [ ] Additional record update and deletion APIs
- [ ] Final registration completion validation
- [ ] Frontend and backend integration
- [ ] End-to-end registration testing

**Status:** Planned registration backend scope completed. Integration pending.

### Milestone 4 — Candidate Dashboard

- [ ] Design candidate dashboard
- [ ] Display candidate profile
- [ ] Display profile completion status
- [ ] Edit candidate profile
- [ ] Display recommended jobs
- [ ] Display application summary
- [ ] Display resume management options

**Status:** Not started

### Milestone 5 — Job Search & Matching

- [ ] Define job data sources
- [ ] Design job database model
- [ ] Implement job ingestion
- [ ] Implement job listing APIs
- [ ] Implement job search
- [ ] Implement job filtering
- [ ] Match jobs based on skills
- [ ] Match jobs based on education
- [ ] Match jobs based on experience
- [ ] Match jobs based on preferences
- [ ] Match jobs based on work authorization
- [ ] Prevent duplicate job listings
- [ ] Verify job freshness and authenticity
- [ ] Integrate job recommendations with frontend

**Status:** Not started

### Milestone 6 — AI Resume Generation

- [ ] Retrieve candidate profile data
- [ ] Retrieve job descriptions
- [ ] Extract relevant job requirements
- [ ] Match candidate qualifications with job requirements
- [ ] Generate job-specific resume content
- [ ] Maintain factual candidate information
- [ ] Implement ATS-friendly resume templates
- [ ] Generate downloadable PDF resumes
- [ ] Store generated resume metadata
- [ ] Integrate resume generation with frontend

**Status:** Not started

Existing resume upload is completed, but AI-generated resumes are a separate feature.

### Milestone 7 — Job Application Tracking

- [ ] Design application database model
- [ ] Implement application creation
- [ ] Implement application history
- [ ] Implement application status updates
- [ ] Track applied jobs
- [ ] Track application dates
- [ ] Support application notes
- [ ] Prevent duplicate application records
- [ ] Integrate application tracking with frontend

**Status:** Not started

### Milestone 8 — Admin Portal

- [ ] Admin authentication and authorization
- [ ] Candidate management
- [ ] Job management
- [ ] Platform activity monitoring
- [ ] Reporting and analytics
- [ ] Subscription management, if included in final scope

**Status:** Planned

### Milestone 9 — Production Deployment

- [ ] Production database configuration
- [ ] Database migration management
- [ ] Production file storage
- [ ] Secure environment configuration
- [ ] Backend deployment
- [ ] Frontend deployment
- [ ] CI/CD configuration
- [ ] Logging and monitoring
- [ ] Security testing
- [ ] Performance testing
- [ ] Backup and recovery strategy
- [ ] Final release

**Status:** Not started

---

## 14. Git & Collaboration Workflow

### 14.1 Branch Structure

| Branch | Purpose |
| :--- | :--- |
| main | Stable production releases |
| dev | Shared development and integration |
| feature/login | Frontend authentication development |
| feature/uniquerole-register | UniqueRole registration development |
| feature/backend-setup | Backend development |

### 14.2 Development Rules

1. All feature work must be based on `dev`.
2. Do not push directly to `main`.
3. Develop backend features inside `backend/`.
4. Develop frontend features inside `frontend/`.
5. Coordinate before modifying another team's files.
6. Update documentation after completing major features.
7. Test changes locally before pushing.
8. Submit pull requests targeting `dev`.
9. Resolve merge conflicts carefully.
10. Merge into `main` only after final integration and testing.

### 14.3 Backend Commit Workflow

From the repository root:

```bash
git branch
git status
```

Verify that the current branch is:

```text
feature/backend-setup
```

Review changes:

```bash
git diff
```

Stage backend files and tracking documents:

```bash
git add backend/
git add BACKEND_TRACK.md
git add PROJECT_TRACK.md
```

Verify staged files:

```bash
git status
git diff --cached
```

Commit changes:

```bash
git commit -m "feat: complete candidate registration backend and resume management"
```

Push the backend feature branch:

```bash
git push -u origin feature/backend-setup
```

Create a pull request on GitHub:

```text
Base branch: dev
Compare branch: feature/backend-setup
```

Review and resolve conflicts before merging.

### 14.4 Files That Must Not Be Committed

- Database passwords
- JWT secrets
- API keys
- Local environment files containing credentials
- Uploaded candidate resumes
- Private file storage directories
- Maven build output
- Node modules
- Unrelated frontend changes
- Temporary test files

Do not stage incidental frontend package-lock changes as part of a backend-only commit.

---

## 15. Immediate Next Steps

- [x] Complete planned candidate registration backend
- [x] Complete resume upload testing
- [x] Update BACKEND_TRACK.md
- [x] Update PROJECT_TRACK.md
- [ ] Review backend changes
- [ ] Commit backend changes
- [ ] Push to feature/backend-setup
- [ ] Create pull request into dev
- [ ] Resolve any merge conflicts
- [ ] Merge backend changes into dev
- [ ] Verify latest frontend and backend code
- [ ] Review final registration API contracts
- [ ] Integrate authentication APIs
- [ ] Integrate all nine registration sections
- [ ] Perform complete registration testing
- [ ] Begin candidate dashboard development

---

## 16. Current Project Summary

**Frontend:** Finalized candidate registration UI is available.

**Backend:** Authentication and all nine planned candidate registration backend sections are implemented.

**Database:** PostgreSQL connectivity and candidate data persistence are working.

**Resume Management:** PDF, DOCX and DOC upload, replacement, download, validation and deletion have passed the planned manual testing stages.

**Current Milestone:** Candidate Registration Backend — Planned Scope Completed.

**Current Backend Branch:** `feature/backend-setup`

**Merge Target:** `dev`

**Next Milestone:** Frontend and Backend Integration.

**Overall Project Status:** Under Active Development.

---

*This document must be updated whenever a major feature, integration task or development milestone is completed.*