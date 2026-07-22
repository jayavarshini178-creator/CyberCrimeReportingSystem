# Cyber Crime Reporting System (CCRS) 🛡️💻

A robust, console-based **Cyber Crime Reporting System** developed in **100% Core Java** following standard **Object-Oriented Programming (OOP)** principles and a clean **Layered Software Architecture**.

This application enables citizens to report cybercrime incidents, track complaint progress in real-time using generated tracking IDs, and allows law enforcement officers/admins to manage, investigate, and update complaint statuses.

---

## 📌 Table of Contents

- [Key Features](#-key-features)
- [Project Architecture](#-project-architecture)
- [Architecture Diagram](#-architecture-diagram)
- [Project Layers Breakdown](#-project-layers-breakdown)
- [Data Models & Schema](#-data-models--schema)
- [System Workflow](#-system-workflow)
- [Prerequisites](#-prerequisites)
- [How to Compile & Run](#-how-to-compile--run)
  - [Using Terminal / Command Line](#1-using-terminal--command-line)
  - [Using IDEs (IntelliJ / Eclipse / VS Code)](#2-using-ides-intellij--eclipse--vs-code)
- [Default Credentials](#-default-credentials)
- [Sample Usage Showcase](#-sample-usage-showcase)
- [OOP Concepts Used](#-oop-concepts-used)
- [Viva & Presentation FAQ](#-viva--presentation-faq)
- [License & Contribution](#-license--contribution)

---

## ✨ Key Features

### 👤 User Module
- **User Registration**: Create a new account with email validation, phone number verification, and password length checks.
- **User Login**: Secure authentication against stored user credentials.
- **File Cyber Crime Complaint**: File complaints under categorized crime types:
  - Online Financial Fraud / Scams
  - Identity Theft & Impersonation
  - Cyber Stalking / Harassment
  - Hacking & Unauthorized Access
  - Phishing / Malicious Software
  - Other Cyber Crimes
- **Track & View Complaints**: View all complaints filed by the logged-in user with real-time status (`Pending`, `Under Investigation`, `Resolved`, `Rejected`).
- **Search Complaints**: Search complaints by Complaint ID, Crime Type, or keyword.
- **Withdraw Complaint**: Cancel/withdraw complaints while they are still in `Pending` state.
- **User Profile**: View user details (`User ID`, `Name`, `Email`, `Phone`).

### 🛡️ Admin Module
- **Admin Authentication**: Pre-configured admin authentication.
- **View All Complaints**: View all complaints filed across all users in the system.
- **Update Investigation Status**: Transition complaint status dynamically (`Pending` ➔ `Under Investigation` ➔ `Resolved` / `Rejected`).
- **Global Search**: Search any complaint in the system by keyword or ID.
- **System Overview & Statistics**: View high-level metrics including total users, total complaints, and breakdown counts by status.

### 🛠️ System Utilities
- **Regex Input Validator**: Validates format for emails, passwords, and phone numbers.
- **Automatic ID Generator**: Generates formatted sequential IDs (`USR1001`, `USR1002`, `CMP1001`, `CMP1002`).
- **In-Memory DataStore**: Lightweight, high-performance data store using Java `ArrayList` collections.

---

## 📁 Project Architecture

```text
CyberCrimeReportingSystem
│
├── src
│   │
│   ├── Main.java                # Main entry point & Console Menu UI
│   │
│   ├── model                    # Data model classes
│   │     ├── User.java
│   │     ├── Complaint.java
│   │     └── Admin.java
│   │
│   ├── service                  # Business logic services
│   │     ├── UserService.java
│   │     ├── ComplaintService.java
│   │     └── AdminService.java
│   │
│   ├── util                     # Helper utilities
│   │     ├── InputValidator.java
│   │     └── IDGenerator.java
│   │
│   └── data                     # Data storage layer
│         └── DataStore.java
│
└── README.md                    # Project documentation
```

---

## 📐 Architecture Diagram

```text
                    +--------------------+
                    |     Main.java      |  (User Interface & Menus)
                    +---------+----------+
                              |
          -----------------------------------
          |                                 |
+---------v----------+            +---------v----------+
|    UserService     |            |    AdminService    |  (Business Logic Layer)
+---------+----------+            +---------+----------+
          |                                 |
          +----------------+----------------+
                           |
                 +---------v----------+
                 |  ComplaintService  |
                 +---------+----------+
                           |
          +----------------+----------------+
          |                                 |
+---------v----------+            +---------v----------+
|     DataStore      |            |   InputValidator   |  (Data & Utility Layer)
+---------+----------+            +--------------------+
          |
   -------+-------
   |             |
+--v---+     +---v-------+
| User |     | Complaint |   (Model Objects)
+------+     +-----------+
```

---

## 🏛 Project Layers Breakdown

### 1. Main Layer (`Main.java`)
- Controls program execution loop.
- Reads inputs safely via `java.util.Scanner`.
- Renders formatted console dashboards for Users and Administrators.

### 2. Model Layer (`src/model/`)
- `User.java`: Encapsulates user details (`userId`, `name`, `email`, `password`, `phone`).
- `Complaint.java`: Encapsulates complaint details (`complaintId`, `userId`, `userName`, `crimeType`, `location`, `description`, `status`, `timestamp`).
- `Admin.java`: Encapsulates administrator credentials (`username`, `password`, `name`).

### 3. Service Layer (`src/service/`)
- `UserService.java`: Contains business rules for user registration and login.
- `ComplaintService.java`: Manages filing, listing, searching, status updating, and deletion of complaints.
- `AdminService.java`: Manages admin login, cross-user complaint retrieval, and system analytics computation.

### 4. Utility Layer (`src/util/`)
- `InputValidator.java`: Validates input formatting (email regex, password requirements, phone digits).
- `IDGenerator.java`: Auto-increments structured tracking IDs (`USR1001`, `CMP1001`).

### 5. Data Layer (`src/data/`)
- `DataStore.java`: Holds `ArrayList<User>`, `ArrayList<Complaint>`, and `ArrayList<Admin>`. Pre-seeds sample data and default admin account.

---

## 📊 Data Models & Schema

### `User` Model
```java
String userId;     // e.g. "USR1001"
String name;       // e.g. "John Doe"
String email;      // e.g. "john@example.com"
String password;   // e.g. "pass123"
String phone;      // e.g. "9876543210"
```

### `Complaint` Model
```java
String complaintId; // e.g. "CMP1001"
String userId;      // e.g. "USR1001"
String userName;    // e.g. "John Doe"
String crimeType;   // e.g. "Online Financial Fraud"
String location;    // e.g. "Mumbai, India"
String description; // e.g. "Unauthorized bank withdrawal..."
String status;      // "Pending" | "Under Investigation" | "Resolved" | "Rejected"
String timestamp;   // e.g. "2026-07-22 21:38:47"
```

---

## 🔄 System Workflow

```text
                        +-------------------+
                        |   Start Program   |
                        +---------+---------+
                                  |
                        +---------v---------+
                        |     Main Menu     |
                        +----+----+----+----+
                             |    |    |
          +------------------+    |    +-------------------+
          |                       |                        |
+---------v----------+  +---------v----------+   +---------v----------+
|  User Registration |  |     User Login     |   |    Admin Login     |
+---------+----------+  +---------+----------+   +---------+----------+
          |                       |                        |
          v                       v                        v
   Create Account          User Dashboard           Admin Dashboard
   Return to Menu         - File Complaint         - View Complaints
                          - View Status            - Update Status
                          - Search / Cancel        - View System Stats
```

---

## ⚙️ Prerequisites

- **Java Development Kit (JDK)**: JDK 8 or higher (JDK 11, 17, or 21 recommended).
- **Operating System**: Windows, macOS, or Linux.
- **Terminal / Shell**: Command Prompt, PowerShell, or Terminal.

---

## 🚀 How to Compile & Run

### 1. Using Terminal / Command Line

Navigate to the project root directory (`CyberCrimeReportingSystem`):

#### **Step A: Compile the Java Source Files**

**Windows (PowerShell / Command Prompt):**
```cmd
javac -d out -sourcepath src src/Main.java src/model/*.java src/service/*.java src/util/*.java src/data/*.java
```

**Linux / macOS (Bash / Terminal):**
```bash
javac -d out -sourcepath src src/Main.java src/model/*.java src/service/*.java src/util/*.java src/data/*.java
```

#### **Step B: Run the Application**

```bash
java -cp out Main
```

---

### 2. Using IDEs (IntelliJ / Eclipse / VS Code)

#### **IntelliJ IDEA**
1. Open IntelliJ IDEA -> `File` -> `Open` -> Select the `CyberCrimeReportingSystem` directory.
2. Ensure `src` is marked as **Sources Root** (Right-click `src` folder -> `Mark Directory as` -> `Sources Root`).
3. Open `src/Main.java`.
4. Click the green **Run** arrow next to `public static void main(String[] args)`.

#### **Eclipse IDE**
1. Open Eclipse -> `File` -> `Import` -> `Existing Projects into Workspace`.
2. Browse and select `CyberCrimeReportingSystem`.
3. Right-click `src/Main.java` -> `Run As` -> `Java Application`.

#### **VS Code**
1. Open VS Code -> `File` -> `Open Folder` -> Select `CyberCrimeReportingSystem`.
2. Ensure the **Extension Pack for Java** is installed.
3. Open `src/Main.java` and click **Run** above `main()`.

---

## 🔑 Default Credentials

The system comes with a pre-configured Administrator account:

| Account Type | Username | Password | Role |
| :--- | :--- | :--- | :--- |
| **Administrator** | `admin` | `admin123` | Chief Cyber Inspector |
| **Demo User** | `john@example.com` | `pass123` | Registered User |

---

## 🖥 Sample Usage Showcase

### 1. Main Menu
```text
================================================================================
                 CYBER CRIME REPORTING SYSTEM (CCRS)                           
================================================================================
 1. Register New User Account
 2. User Login
 3. Admin Login
 4. Cyber Crime Safety & Portal Info
 5. Exit System
================================================================================
```

### 2. Filing a Complaint (User Dashboard)
```text
--- [ FILE NEW COMPLAINT ] ---
Select Crime Type:
 1. Online Financial Fraud / Scams
 2. Identity Theft & Impersonation
 3. Cyber Stalking / Harassment
 4. Hacking & Unauthorized Access
 5. Phishing / Malicious Software
 6. Other Cyber Crime
Select type (1-6): 1
Enter Incident Location / Website URL / Platform: Bank Website
Enter Detailed Description of the Incident: Phishing email stole credentials.

[+] Complaint filed successfully!
[+] Generated Complaint ID: CMP1002
[+] Current Status: Pending
```

### 3. Admin Status Update & Statistics
```text
--- [ SYSTEM OVERVIEW & STATISTICS ] ---
 Under Investigation    : 1
 Total Users            : 2
 Resolved               : 0
 Total Complaints       : 2
 Rejected               : 0
 Pending                : 1
-----------------------------------------
```

---

## 💡 OOP Concepts Used

1. **Encapsulation**: All class attributes in `model` package are `private` with public getters/setters.
2. **Abstraction**: Complex storage operations and validations are hidden inside Service & Utility classes.
3. **Layered Architecture (Separation of Concerns)**: Clear boundaries between Presentation (`Main`), Logic (`Service`), Data Storage (`DataStore`), and Models (`Model`).
4. **Collections Framework**: Dynamic list management using `java.util.ArrayList` and `java.util.Map`.
5. **Modularity**: Code organized logically into standard Java packages (`model`, `service`, `util`, `data`).

---

## ❓ Viva & Presentation FAQ

**Q1: What architecture does this project use?**  
> *Answer:* It uses a **5-Layer Architecture** consisting of Main (UI), Service (Business Logic), Model (Data Objects), Utility (Helpers/Validators), and Data (In-Memory Collection Store).

**Q2: How is data stored without a database?**  
> *Answer:* Data is stored in-memory using `ArrayList` collections inside `DataStore.java`.

**Q3: How are unique IDs generated?**  
> *Answer:* `IDGenerator.java` uses thread-safe static counter variables to prefix IDs (e.g. `USR1001`, `CMP1001`).

**Q4: How does status tracking work?**  
> *Answer:* When a complaint is filed, its status is set to `Pending`. An Admin can log in and update the status to `Under Investigation`, `Resolved`, or `Rejected`.

---

## 📄 License & Summary

This project is created for educational demonstrations, academic viva presentations, and learning Java layered application design.

*Made with Core Java.*
