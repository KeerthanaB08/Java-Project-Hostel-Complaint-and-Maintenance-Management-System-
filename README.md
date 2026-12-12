# Hostel Complaint & Maintenance Management System

A complete Java Spring Boot web application for managing hostel complaints.

---

## Prerequisites

| Tool | Required |
|------|----------|
| Java JDK 17+ | ✅ (JDK 26 detected on this machine) |
| Maven 3.9+ | ✅ (use `mvnw.cmd` wrapper below) |
| MySQL 8.x | ✅ Must be running on localhost:3306 |

---

## Quick Start

### 1. Configure MySQL

Open `src/main/resources/application.properties` and update if your MySQL credentials differ:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

The database `hostel_complaints` is created automatically on first run.

### 2. Install Maven (if not already installed)

Download from https://maven.apache.org/download.cgi  
Extract and add `bin/` to your system PATH.

OR use the wrapper (downloads Maven automatically):

### 3. Run the Application

```cmd
cd "c:\Users\chint\OneDrive\Dokumen\PT project\Hostelcomplaintsystem"
mvn spring-boot:run
```

Or with the wrapper:
```cmd
mvnw.cmd spring-boot:run
```

### 4. Open the App

http://localhost:8080

---

## Default Credentials

### Admin / Warden
| Username | Password |
|----------|----------|
| admin    | admin@123 |

### Maintenance Staff
| Staff ID | Department | Password |
|----------|------------|----------|
| ELEC01   | Electrical | staff@123 |
| PLUMB01  | Plumbing   | staff@123 |
| CLEAN01  | Cleaning   | staff@123 |
| WIFI01   | Wi-Fi      | staff@123 |
| FURN01   | Furniture  | staff@123 |
| CARP01   | Carpenter  | staff@123 |
| GEN01    | General    | staff@123 |

### Students
Students register themselves at: http://localhost:8080/student/register

---

## Valid Room Numbers

Rooms follow the pattern: `[Floor][Unit]` where:
- Floor: 1–4
- Unit: 01–15

**Valid examples:** 101, 115, 201, 305, 412  
**Invalid examples:** 0, 116, 500, abc

---

## System Flow

```
Student registers (own Register Number as ID, own Room Number)
  ↓
Student logs in → Student Dashboard
  ↓
Submit Complaint → Select Category + Description + Priority
  ↓
System auto-assigns to correct Maintenance Staff based on category
  ↓
Staff logs in → Sees ONLY their category's complaints
  ↓
Staff updates Status: Assigned → In Progress → Resolved
  ↓
Student sees updated status in their dashboard
  ↓
Admin/Warden can see ALL complaints and ALL students
```

---

## Role-Based Access

| Role | Access |
|------|--------|
| STUDENT | Own profile, own complaints, submit complaints |
| STAFF | Only complaints assigned to their department |
| ADMIN | All students, all complaints, all statuses |
# Java-Project-Hostel-Complaint-and-Maintenance-Management-System-
A web-based Hostel Complaint and Maintenance Management System developed using Java, Spring Boot, MySQL, Thymeleaf, HTML, CSS, and JavaScript. It helps students submit complaints and allows staff, wardens, and admins to manage and track maintenance requests efficiently.
