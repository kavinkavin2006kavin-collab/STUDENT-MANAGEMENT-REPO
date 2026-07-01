# Student Management System (Full Stack)

A beginner-friendly full-stack web application to manage students, built with:

- **Backend**: Java + Spring Boot (layered architecture: Controller → Service → Repository)
- **Database**: H2 (in-memory, zero setup) — MySQL config included as an option
- **Frontend**: Plain HTML, CSS, and JavaScript (fetch API, no frameworks)

---

## 📁 Folder Structure

```
StudentManagementSystem/
├── backend/                                  # Spring Boot backend
│   ├── pom.xml                               # Maven dependencies
│   └── src/main/
│       ├── java/com/example/sms/
│       │   ├── SmsApplication.java           # Main entry point
│       │   ├── controller/
│       │   │   ├── StudentController.java    # REST API for students
│       │   │   └── AuthController.java       # Simple login/logout API
│       │   ├── service/
│       │   │   ├── StudentService.java       # Service interface
│       │   │   └── StudentServiceImpl.java   # Business logic
│       │   ├── repository/
│       │   │   └── StudentRepository.java    # Spring Data JPA repository
│       │   ├── entity/
│       │   │   └── Student.java              # Student DB entity + validation
│       │   ├── dto/
│       │   │   └── LoginRequest.java         # Login request object
│       │   ├── exception/
│       │   │   ├── ResourceNotFoundException.java
│       │   │   └── GlobalExceptionHandler.java
│       │   └── config/
│       │       └── CorsConfig.java           # Allows frontend to call backend
│       └── resources/
│           └── application.properties        # DB + server config
│
└── frontend/                                 # Plain HTML/CSS/JS frontend
    ├── index.html                            # Login page
    ├── dashboard.html                        # Dashboard page
    ├── add-student.html                      # Add student form
    ├── view-students.html                    # Students table (edit/delete)
    ├── css/
    │   └── style.css                         # Shared styling
    └── js/
        ├── auth.js                           # Shared auth/session helper
        ├── login.js                          # Login page logic
        ├── dashboard.js                      # Dashboard page logic
        ├── add-student.js                    # Add student form logic
        └── view-students.js                  # Table + edit/delete logic
```

---

## 🚀 How to Run (Step by Step)

### Requirements
- **JDK 17+** installed (`java -version` to check)
- **Maven** installed (`mvn -version` to check) — or use an IDE like IntelliJ/Eclipse/VS Code which bundles Maven
- A modern web browser (Chrome, Firefox, Edge)

### Step 1: Run the Backend

```bash
cd StudentManagementSystem/backend
mvn spring-boot:run
```

Wait until you see in the console:
```
Student Management System backend started!
API base URL: http://localhost:8080
```

The backend uses the **H2 in-memory database** by default — no installation needed.
You can view the database in your browser at: `http://localhost:8080/h2-console`
(JDBC URL: `jdbc:h2:mem:studentdb`, username: `sa`, password: blank)

> **Using an IDE instead?** Simply open the `backend` folder as a Maven project
> and run `SmsApplication.java` directly.

### Step 2: Run the Frontend

The frontend is plain HTML/CSS/JS, so you have two easy options:

**Option A — Just open the file:**
Double-click `frontend/index.html` to open it directly in your browser.

**Option B — Use a local server (recommended, avoids some browser quirks):**
```bash
cd StudentManagementSystem/frontend
python3 -m http.server 5500
```
Then visit `http://localhost:5500` in your browser.

### Step 3: Log In

Use the hardcoded demo credentials shown on the login page:
- **Username:** `admin`
- **Password:** `admin123`

After logging in, you'll land on the Dashboard, where you can navigate to
**Add Student** or **View Students**.

---

## 🔌 REST API Reference

| Method | Endpoint          | Description               |
|--------|-------------------|----------------------------|
| POST   | `/students`       | Add a new student           |
| GET    | `/students`       | Get all students            |
| GET    | `/students/{id}`  | Get a single student by ID  |
| PUT    | `/students/{id}`  | Update a student             |
| DELETE | `/students/{id}`  | Delete a student             |
| POST   | `/login`          | Log in (hardcoded credentials) |
| POST   | `/logout`         | Log out                      |

### Example: Add a Student (POST /students)
Request body:
```json
{
  "name": "Priya Sharma",
  "email": "priya@example.com",
  "course": "B.Sc Computer Science"
}
```

---

## 🔐 About the Login System

This project includes a **simple, hardcoded login** to teach the *concept* of
authentication in a full-stack app:
- Username/password are hardcoded in `AuthController.java` (`admin` / `admin123`).
- On success, the backend generates a random token, and the frontend stores it
  in `localStorage`.
- Pages check for this token before showing content (see `auth.js`).

⚠️ **This is for learning purposes only** — it is not secure enough for a real
production app. A production system would use **Spring Security** with hashed
passwords and proper session/JWT-based authentication.

---

## 🗄️ Switching from H2 to MySQL

By default the app uses H2 (in-memory, resets on restart). To use a real,
persistent MySQL database instead:

1. Make sure MySQL is installed and running.
2. Create a database (optional — the app can auto-create it):
   ```sql
   CREATE DATABASE student_management;
   ```
3. Open `backend/src/main/resources/application.properties`, comment out the
   H2 lines, and uncomment the MySQL lines, updating the username/password to
   match your MySQL setup.
4. Restart the backend.

---

## ✅ Features Implemented

- [x] Login page with basic authentication
- [x] Dashboard with navigation
- [x] Add Student form with validation
- [x] View Students table with inline Edit and Delete
- [x] REST APIs: POST / GET / PUT / DELETE `/students`
- [x] Layered backend architecture (Controller → Service → Repository)
- [x] Server-side validation (`@NotBlank`, `@Email`) + clean JSON error responses
- [x] Frontend form validation before sending requests
- [x] File-free, dependency-free frontend (pure HTML/CSS/JS + fetch API)

Enjoy building on top of this project! 🎓
