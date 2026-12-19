# Study_Scheduler
Peer-to-Peer Study Room &amp; Doubt Session Scheduler using Java JDBC and MySQL
# 📚 Peer-to-Peer Study Room & Doubt Session Scheduler

A Java-based console application that helps students collaborate, create study rooms, schedule study sessions, book sessions, and solve academic doubts through peer-to-peer learning.

The project uses **Java, JDBC, MySQL, and Maven** to provide a database-driven platform where students can connect, learn together, and help each other academically.

---

## 🚀 Project Overview

The Peer-to-Peer Study Room & Doubt Session Scheduler is designed to make collaborative learning easier.

Students can register and log in to the application, create or join study rooms, schedule study sessions, book available sessions, and post academic doubts. Other students can offer help and resolve those doubts.

The application demonstrates the practical implementation of Java programming, Object-Oriented Programming (OOP), JDBC connectivity, and relational database management using MySQL.

## ✨ Features

### 👤 Student Management
- Student registration.
- Secure student login.
- Password hashing for improved security.
- View student profile.
- Database-backed authentication.

### 📖 Study Room Management
- Create study rooms.
- View all available study rooms.
- Join existing study rooms.
- Manage room membership.

### 📅 Study Session Management
- Schedule study sessions.
- View all scheduled sessions.
- Book available study sessions.
- Cancel existing bookings.
- Manage session availability.

### 💡 Doubt Session Management
- Post academic doubts.
- View open doubts posted by students.
- Offer help to students.
- Resolve doubts after receiving assistance.

### 🗄️ Database Management
- MySQL database integration.
- JDBC-based database connectivity.
- CRUD operations.
- Prepared statements for database queries.
- Relational tables with primary and foreign keys.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 26) | Core application development |
| JDBC | Database connectivity |
| MySQL | Relational database management |
| Maven | Dependency and project management |
| VS Code | Development environment |
| Git & GitHub | Version control and project hosting |

---

## 📂 Project Structure

```text
study-scheduler/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── studyroom/
│                   │
│                   ├── Main.java
│                   │
│                   ├── dao/
│                   │   ├── StudentDAO.java
│                   │   ├── StudyRoomDAO.java
│                   │   ├── StudySessionDAO.java
│                   │   ├── BookingDAO.java
│                   │   └── DoubtSessionDAO.java
│                   │
│                   ├── model/
│                   │   ├── Student.java
│                   │   ├── StudyRoom.java
│                   │   ├── StudySession.java
│                   │   └── DoubtSession.java
│                   │
│                   ├── service/
│                   │   └── Application service classes
│                   │
│                   └── util/
│                       └── DBConnection.java
│
├── pom.xml
└── README.md
```

---

## ⚙️ Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/study-scheduler.git
```

### 2. Navigate to the Project Directory

```bash
cd study-scheduler
```

### 3. Configure MySQL

Start your MySQL server and create the database:

```sql
CREATE DATABASE study_scheduler;
```

Select the database:

```sql
USE study_scheduler;
```

Create the required tables using the SQL schema provided with the project.

### 4. Configure Database Connection

Open:

```text
src/main/java/com/studyroom/util/DBConnection.java
```

Update your MySQL credentials:

```java
String url = "jdbc:mysql://localhost:3306/study_scheduler";
String username = "root";
String password = "YOUR_MYSQL_PASSWORD";
```

**Note:** Never upload your actual database password or other credentials to GitHub.

### 5. Build the Project

Make sure Java JDK and Maven are installed.

Run:

```bash
mvn clean compile
```

### 6. Run the Application

Run the `Main.java` file from VS Code or use Maven to execute the main class after configuring the appropriate execution command.

---

## 🗃️ Database

The project uses MySQL database named:

`study_scheduler`

The database includes tables for:

- `students` – Stores student registration and login information.
- `study_rooms` – Stores study room details.
- `study_sessions` – Stores scheduled study sessions.
- `bookings` – Maintains student session bookings.
- `doubt_sessions` – Stores academic doubts and their status.
- `room_members` – Maintains student membership in study rooms.

---

## 🔐 Security Implementation

- Passwords are hashed instead of being stored as plain text.
- PBKDF2 with HMAC-SHA256 is used for password hashing.
- Random salts are generated for password protection.
- JDBC PreparedStatements are used to help prevent SQL injection.

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Java Object-Oriented Programming.
- Java Database Connectivity (JDBC).
- MySQL database design and management.
- SQL queries and CRUD operations.
- DAO and service-layer architecture.
- Exception handling in Java.
- Password hashing and authentication.
- Maven project management.
- Building real-world database-driven applications.

---

## 🔮 Future Enhancements

- Graphical user interface using JavaFX or a web frontend.
- Real-time group chat functionality.
- Email notifications for scheduled sessions.
- Student ratings and feedback.
- Advanced session search and filtering.
- Online meeting integration.

---

## 👨‍💻 Author

**Deevansh Yadav**

Computer Science & Engineering Student

GitHub: [Your GitHub Profile](https://github.com/YOUR-USERNAME)

---

## ⭐ Support

If you find this project interesting or useful, consider giving this repository a ⭐ on GitHub!

**Built with Java ❤️ to make peer-to-peer learning easier.**
