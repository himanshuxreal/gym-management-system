# Gym Management System

A complete, production-quality Gym Management System built with **Java Swing** and **SQLite**.  
Designed for academic viva demonstration with strict OOP principles and layered architecture.

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Java (JDK 8+) | Core programming language |
| Java Swing | GUI (Graphical User Interface) |
| SQLite | Lightweight file-based database |
| JDBC | Database connectivity |
| Maven | Build tool & dependency management |

---

## Architecture (4-Layer)

```
┌─────────────────────────────────────────────┐
│           UI LAYER (Swing Panels)           │
│  LoginFrame, MainFrame, MemberPanel, ...    │
├─────────────────────────────────────────────┤
│         SERVICE LAYER (Business Logic)      │
│  MemberService, TrainerService, ...         │
├─────────────────────────────────────────────┤
│          DAO LAYER (Database Access)        │
│  MemberDAO/Impl, TrainerDAO/Impl, ...       │
├─────────────────────────────────────────────┤
│          MODEL LAYER (POJOs)                │
│  Person, Member, Trainer, ...               │
└─────────────────────────────────────────────┘
              ↕ JDBC (SQLite)
         ┌──────────┐
         │  gym.db  │
         └──────────┘
```

**Data Flow:** UI → Service → DAO → Database → DAO → Service → UI

---

## Folder Structure

```
GYM MANAGEMENT SYSTEM/
├── pom.xml                          # Maven build config
├── schema.sql                       # Database schema reference
├── README.md                        # This file
├── gym.db                           # SQLite database (auto-created)
└── src/main/java/gym/
    ├── GymApp.java                  # Main entry point
    ├── model/                       # Layer 1: POJOs
    │   ├── Person.java              #   Abstract base class
    │   ├── Member.java              #   Extends Person
    │   ├── Trainer.java             #   Extends Person
    │   ├── MembershipPlan.java
    │   ├── Attendance.java
    │   └── Payment.java
    ├── dao/                         # Layer 2: Database access
    │   ├── DBConnection.java        #   Central JDBC connection
    │   ├── DatabaseInitializer.java #   Schema + sample data
    │   ├── MemberDAO.java           #   Interface (abstraction)
    │   ├── MemberDAOImpl.java       #   Implementation
    │   ├── TrainerDAO.java
    │   ├── TrainerDAOImpl.java
    │   ├── MembershipPlanDAO.java
    │   ├── MembershipPlanDAOImpl.java
    │   ├── AttendanceDAO.java
    │   ├── AttendanceDAOImpl.java
    │   ├── PaymentDAO.java
    │   └── PaymentDAOImpl.java
    ├── service/                     # Layer 3: Business logic
    │   ├── AuthService.java
    │   ├── MemberService.java
    │   ├── TrainerService.java
    │   ├── MembershipPlanService.java
    │   ├── AttendanceService.java
    │   ├── PaymentService.java
    │   └── ReportService.java
    └── ui/                          # Layer 4: Swing GUI
        ├── UIConstants.java         #   Colors, fonts, dimensions
        ├── LoginFrame.java          #   Login screen
        ├── MainFrame.java           #   Main window + sidebar
        ├── DashboardPanel.java      #   Summary statistics
        ├── MemberPanel.java         #   Member CRUD
        ├── TrainerPanel.java        #   Trainer CRUD
        ├── MembershipPlanPanel.java #   Plan management
        ├── AttendancePanel.java     #   Attendance tracking
        ├── PaymentPanel.java        #   Payment recording
        └── ReportPanel.java         #   Reports with tabs
```

---

## Setup Instructions

### Prerequisites
- **JDK 8+** installed (`java -version` to verify)
- **Maven** installed (`mvn -version` to verify)

### Step 1: Compile
```bash
cd "GYM MANAGEMENT SYSTEM"
mvn clean compile
```

### Step 2: Run
```bash
mvn exec:java
```

### Step 3: Login
- **Username:** `admin`
- **Password:** `admin123`

### Alternative: Build FAT JAR
```bash
mvn clean package
java -jar target/gym-management-system-1.0-SNAPSHOT.jar
```

---

## Modules

| Module | Features |
|---|---|
| **Authentication** | Admin login with database-stored credentials |
| **Dashboard** | Summary cards (members, trainers, revenue, pending) |
| **Members** | Add, Update, Delete, View in JTable |
| **Trainers** | Add, Update, Delete, View in JTable |
| **Plans** | Monthly/Quarterly/Yearly plan management |
| **Attendance** | Mark Present/Absent with date tracking |
| **Payments** | Record payments, track Paid/Pending status |
| **Reports** | Active members, expired plans, payment summaries |

---

## OOP Principles Demonstrated

| Principle | Where |
|---|---|
| **Encapsulation** | All model fields are private with getters/setters |
| **Inheritance** | `Member` and `Trainer` extend abstract `Person` class |
| **Abstraction** | DAO interfaces (`MemberDAO`, `TrainerDAO`, etc.) |
| **Polymorphism** | Service layer uses interface types: `MemberDAO dao = new MemberDAOImpl()` |

---

## Database Design

- **SQLite** file: `gym.db` (auto-created on first run)
- Tables: `users`, `members`, `trainers`, `membership_plans`, `attendance`, `payments`
- Uses `PRIMARY KEY AUTOINCREMENT` and `FOREIGN KEY` constraints
- All queries use `PreparedStatement` (prevents SQL injection)

---

## Default Login Credentials

| Username | Password | Role |
|---|---|---|
| admin | admin123 | Administrator |

---

## Sample Data

Pre-loaded on first run:
- 3 Trainers (Weight Training, Yoga, Cardio)
- 3 Membership Plans (Monthly, Quarterly, Yearly)
- 3 Members with assigned plans and trainers
- 3 Payment records
- 3 Attendance records
