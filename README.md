# Cyber Crime Reporting System (CCRS) 🛡️💻

A simple, lightweight, and clean console-based **Cyber Crime Reporting System** developed in **100% Core Java**.

This application enables citizens to report cybercrime incidents, track complaint progress in real-time using generated tracking IDs, and allows law enforcement officers/admins to manage, investigate, and update complaint statuses.

---

## 📌 Project Structure

The project has been simplified into **3 clean Java files** located directly in `src/`:

```
CyberCrimeReportingSystem/
├── src/
│   ├── Main.java          # CLI application entry point, menu system & controller logic
│   ├── User.java          # Data model for users & administrators
│   └── Complaint.java     # Data model for cyber crime complaints
└── README.md
```

---

## ✨ Key Features

### 👤 User Module
- **User Registration**: Create a new account with email validation and unique User ID generation (`USR1001`, `USR1002`, ...).
- **User Login**: Authenticate using email and password.
- **File Cyber Crime Complaint**: Report incidents under key crime categories (Financial Fraud, Identity Theft, Harassment, Hacking, Phishing, etc.) with auto-generated Complaint IDs (`CMP1001`, `CMP1002`, ...).
- **Track & View Complaints**: Monitor complaint status in real-time (`Pending`, `Under Investigation`, `Resolved`, `Rejected`).
- **Search Complaints**: Search complaints by Complaint ID, Crime Type, Location, or Keyword.
- **Withdraw Complaint**: Cancel/delete pending complaints.
- **User Profile**: View account details.

### 🛡️ Admin Module
- **Admin Authentication**: Default credentials (`admin` / `admin123`).
- **View All Complaints**: Monitor all reported crimes across all system users.
- **Update Status**: Update complaint investigation status (`Pending` ➔ `Under Investigation` ➔ `Resolved` / `Rejected`).
- **System Statistics**: Overview of registered users, total complaints, and breakdown by investigation status.

---

## 🚀 How to Compile & Run

### Using Terminal / Command Line

1. Open your terminal or Command Prompt in the project root directory.
2. Compile the Java files:
   ```bash
   javac -d out src/*.java
   ```
3. Run the application:
   ```bash
   java -cp out Main
   ```

---

## 🔑 Default Credentials

- **Admin Username**: `admin`
- **Admin Password**: `admin123`
- **Sample User**: `john@example.com` / `pass123`
