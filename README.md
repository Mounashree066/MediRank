# 🏥 MediRank — Smart Hospital Ranking & Disease Recommendation System

> A full-stack web application that helps patients in **Karnataka** find and compare the best hospitals district-wise, filtered by disease specialization and budget — powered by a weighted ranking algorithm and JWT-secured REST APIs.

---

## 📌 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Database Design](#database-design)
- [Ranking Algorithm](#ranking-algorithm)
- [API Endpoints](#api-endpoints)
- [Frontend Pages](#frontend-pages)
- [Role-Based Access](#role-based-access)
- [Setup & Installation](#setup--installation)
- [Screenshots](#screenshots)

---

## 📖 Overview

**MediRank** is a Smart Hospital Ranking and Disease Recommendation System built specifically for **Karnataka**, covering all **30 districts**. Patients can search hospitals by district, filter by disease specialization and budget, view ranked results, check real-time bed availability, book appointments, and write reviews.

The system uses a **weighted scoring formula** to rank hospitals fairly based on multiple quality indicators. Admin users can manage hospital data, doctors, diseases, and bed availability through a dedicated admin panel.

---

## ✨ Features

### 👤 Patient
- Register and login with personal email and password
- Search hospitals by **district** (all 30 Karnataka districts)
- Filter by **disease specialization** and **budget (₹ in Lakhs)**
- View **ranked hospital list** — results shown only after search
- Click on a hospital to see detailed information
- See **which diseases** the hospital is famous for (clickable tags)
- Check **real-time bed availability** (General, ICU, Emergency, Ventilators)
- View **doctor profiles** with specialization, qualification and ratings
- **Book appointments** with doctors
- **Write reviews** and ratings for hospitals
- Personal dashboard with appointment history

### 🏥 Hospital Admin
- Register with secret code (`HOSP@2026`)
- Add and manage doctors for their hospital
- Update bed availability in real time
- Add disease categories

### 👑 Super Admin
- Register with secret code (`SUPER@2026`)
- Add new hospitals to the system
- Delete hospitals
- Manage diseases
- View all hospital rankings and statistics

### 🔒 Security
- JWT (JSON Web Token) based authentication
- Role-based access control (PATIENT / HOSPITAL_ADMIN / SUPER_ADMIN)
- Secret-code-protected admin registration
- Spring Security configuration

---

## 🛠 Tech Stack

### Backend
| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 3.5 | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT (jjwt 0.12.6) | Token-based Auth |
| Spring Data JPA | ORM Layer |
| Hibernate 6.6 | Database Mapping |
| Maven | Build Tool |

### Frontend
| Technology | Purpose |
|---|---|
| HTML5 | Structure |
| CSS3 | Styling |
| JavaScript (ES6+) | Client-side Logic |
| Bootstrap 5.3 | UI Components |
| Font Awesome 6.4 | Icons |
| Fetch API | Backend Communication |

### Database & Tools
| Tool | Purpose |
|---|---|
| MySQL 8.0 | Relational Database |
| MySQL Workbench | Database Management |
| Spring Tools Suite (STS) | IDE |
| VS Code | Frontend Development |
| Thunder Client | API Testing |
| Git & GitHub | Version Control |

---

## 📁 Project Structure

```
hospital-system/                    ← Spring Boot (Maven) Project
├── src/main/java/com/hospital/
│   ├── config/
│   │   ├── JwtAuthenticationFilter.java
│   │   └── SecurityConfig.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── HospitalController.java
│   │   ├── DoctorController.java
│   │   ├── AppointmentController.java
│   │   ├── ReviewController.java
│   │   ├── BedController.java
│   │   └── DiseaseController.java
│   ├── service/
│   │   ├── AuthService.java
│   │   ├── CustomUserDetailsService.java
│   │   ├── HospitalService.java
│   │   ├── DoctorService.java
│   │   ├── AppointmentService.java
│   │   ├── ReviewService.java
│   │   ├── BedService.java
│   │   └── DiseaseService.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── HospitalRepository.java
│   │   ├── DoctorRepository.java
│   │   ├── AppointmentRepository.java
│   │   ├── ReviewRepository.java
│   │   ├── BedRepository.java
│   │   └── DiseaseRepository.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Hospital.java
│   │   ├── Doctor.java
│   │   ├── Appointment.java
│   │   ├── Review.java
│   │   ├── Bed.java
│   │   └── Disease.java
│   ├── dto/
│   │   ├── AuthRequest.java
│   │   ├── AuthResponse.java
│   │   ├── HospitalRequest.java
│   │   ├── DoctorRequest.java
│   │   ├── AppointmentRequest.java
│   │   ├── ReviewRequest.java
│   │   └── BedRequest.java
│   ├── util/
│   │   └── JwtUtil.java
│   └── HospitalSystemApplication.java
├── src/main/resources/
│   └── application.properties
└── pom.xml

hospital-frontend/                  ← Frontend (HTML/CSS/JS)
├── css/
│   └── style.css
├── js/
│   └── api.js
├── index.html
├── login.html
├── register.html
├── search.html
├── hospital.html
├── dashboard.html
└── admin.html
```

---

## 🗄 Database Design

### Tables (8 total)

```sql
users           → user_id, name, email, password, role, created_at
hospitals       → hospital_id, name, state, city, address, contact,
                  website, specialization, success_rate, doctor_rating,
                  patient_rating, infrastructure_score, cost_efficiency,
                  rank_score, created_at
doctors         → doctor_id, hospital_id, name, specialization,
                  qualification, experience, rating
diseases        → disease_id, disease_name
hospital_diseases → id, hospital_id, disease_id  (Many-to-Many)
appointments    → appointment_id, patient_id, doctor_id,
                  appointment_date, status, created_at
reviews         → review_id, patient_id, hospital_id,
                  rating, comment, created_at
beds            → bed_id, hospital_id, general_beds, icu_beds,
                  emergency_beds, ventilators
```

### Entity Relationships
```
User       ──< Appointment >── Doctor ──> Hospital
User       ──< Review      >── Hospital
Hospital   ──< Bed
Hospital   >──< Disease (via hospital_diseases)
Hospital   ──< Doctor
```

---

## 📊 Ranking Algorithm

Hospitals are ranked using a **weighted scoring formula**:

```java
double rankScore =
    (successRate        * 0.40)   // 40% — Treatment success rate
  + (patientRating      * 0.25)   // 25% — Patient satisfaction
  + (doctorRating       * 0.20)   // 20% — Doctor quality
  + (infrastructureScore* 0.10)   // 10% — Facilities & equipment
  + (costEfficiency     * 0.05);  //  5% — Affordability
```

### Budget Filter Logic
| Budget | Filter Applied |
|---|---|
| Below ₹5 Lakhs | costEfficiency >= 8.5 |
| ₹5 – ₹10 Lakhs | costEfficiency >= 7.0 |
| Above ₹10 Lakhs | No filter (show all) |

---

## 🔌 API Endpoints

### Authentication
| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register new user |
| POST | `/api/auth/login` | Public | Login and get JWT token |

### Hospitals
| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | `/api/hospitals/ranked` | Public | Get all hospitals ranked |
| GET | `/api/hospitals/search?state=&disease=` | Public | Search by district + disease |
| GET | `/api/hospitals/all` | Public | Get all hospitals |
| GET | `/api/hospitals/{id}` | Public | Get hospital by ID |
| POST | `/api/hospitals/add` | SUPER_ADMIN | Add new hospital |
| PUT | `/api/hospitals/update/{id}` | ADMIN | Update hospital |
| DELETE | `/api/hospitals/delete/{id}` | SUPER_ADMIN | Delete hospital |

### Doctors
| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | `/api/doctors/hospital/{hospitalId}` | Public | Get doctors by hospital |
| GET | `/api/doctors/{id}` | Public | Get doctor by ID |
| POST | `/api/doctors/add` | ADMIN | Add doctor |
| PUT | `/api/doctors/update/{id}` | ADMIN | Update doctor |
| DELETE | `/api/doctors/delete/{id}` | ADMIN | Delete doctor |

### Appointments
| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/appointments/book` | Authenticated | Book appointment |
| GET | `/api/appointments/patient/{id}` | Authenticated | Patient's appointments |
| GET | `/api/appointments/hospital/{id}` | ADMIN | Hospital's appointments |
| PUT | `/api/appointments/status/{id}?status=` | ADMIN | Update status |
| PUT | `/api/appointments/cancel/{id}` | Authenticated | Cancel appointment |

### Reviews
| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/reviews/add` | Authenticated | Add review |
| GET | `/api/reviews/hospital/{id}` | Public | Get hospital reviews |
| GET | `/api/reviews/rating/{id}` | Public | Get average rating |

### Beds
| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/beds/update` | ADMIN | Update bed availability |
| GET | `/api/beds/hospital/{id}` | Public | Get bed info |

### Diseases
| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | `/api/diseases/all` | Public | Get all diseases |
| POST | `/api/diseases/add?diseaseName=` | ADMIN | Add disease |
| DELETE | `/api/diseases/delete/{id}` | ADMIN | Delete disease |

---

## 🖥 Frontend Pages

| Page | File | Description |
|---|---|---|
| Home | `index.html` | Search hospitals by district, disease, budget |
| Login | `login.html` | Email + password login |
| Register | `register.html` | Role-based registration with secret code for admins |
| Search | `search.html` | Advanced search with filters and sorting |
| Hospital Detail | `hospital.html` | Full hospital info, diseases, doctors, beds, reviews |
| Patient Dashboard | `dashboard.html` | Appointment history, quick search |
| Admin Panel | `admin.html` | Manage hospitals, doctors, diseases, beds |

---

## 👥 Role-Based Access

| Feature | Patient | Hospital Admin | Super Admin |
|---|---|---|---|
| Search hospitals | ✅ | ✅ | ✅ |
| View hospital details | ✅ | ✅ | ✅ |
| Book appointment | ✅ | ✅ | ✅ |
| Write review | ✅ | ✅ | ✅ |
| Add doctors | ❌ | ✅ | ✅ |
| Update beds | ❌ | ✅ | ✅ |
| Add diseases | ❌ | ✅ | ✅ |
| Add hospitals | ❌ | ❌ | ✅ |
| Delete hospitals | ❌ | ❌ | ✅ |

### Registration Secret Codes
```
Hospital Admin  →  HOSP@2026
Super Admin     →  SUPER@2026
Patient         →  No code needed
```

---

## ⚙️ Setup & Installation

### Prerequisites
- Java 21
- Maven 3.9+
- MySQL 8.0
- Node.js (optional, for Live Server)
- VS Code with Live Server extension

---

### Step 1 — Clone the Repository
```bash
git clone https://github.com/your-username/medirank-hospital-system.git
cd medirank-hospital-system
```

---

### Step 2 — Database Setup

Open **MySQL Workbench** and run:

```sql
CREATE DATABASE hospital_db;
```

Then run the full schema script from `/database/schema.sql`
(or let Spring Boot auto-create tables via JPA on first run).

---

### Step 3 — Configure Application Properties

Open `src/main/resources/application.properties`:

```properties
server.port=8081

spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false

app.jwt.secret=HospitalSystemSecretKey2024VeryLongSecretKeyForJWT
app.jwt.expiration=86400000

spring.application.name=hospital-system
```

---

### Step 4 — Run the Backend

Open the project in **Spring Tools Suite (STS)** or any IDE:

```bash
# Using Maven
mvn spring-boot:run
```

Or right-click `HospitalSystemApplication.java` → Run As → Spring Boot App.

Server starts at: `http://localhost:8081`

---

### Step 5 — Run the Frontend

Open the `hospital-frontend` folder in **VS Code**:

- Install the **Live Server** extension
- Right-click `index.html` → **Open with Live Server**
- App opens at: `http://127.0.0.1:5500`

---

### Step 6 — Register First Admin

Go to `http://127.0.0.1:5500/register.html`:
1. Click **Super Admin** card
2. Enter secret code: `SUPER@2026`
3. Enter your name, email, password
4. Click **Create Account**

---

## 📋 Sample Data

The project includes 30+ pre-loaded Karnataka hospitals across districts including:

- **Bangalore Urban** — Apollo, Manipal, Fortis, Narayana, HCG
- **Mysuru** — JSS, Columbia Asia, Narayana, Vikram
- **Mangaluru** — KMC, AJ Hospital, Yenepoya
- **Udupi** — Kasturba Hospital Manipal
- **Hubli-Dharwad** — KIMS, SDM Hospital
- And more across all 30 districts...

---

## 🤝 Contributing

1. Fork the repository
2. Create a new branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

