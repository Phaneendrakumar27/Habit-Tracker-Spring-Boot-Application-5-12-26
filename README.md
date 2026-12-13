# Habit Tracker – REST API

A Habit Tracker application built using **Spring Boot, Spring Data JPA, MySQL, and React**. This application allows users to create, view, update, and delete habits, as well as retrieve habits based on their category.

## 🚀 Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

### Frontend
- React.js
- JavaScript
- HTML
- CSS
- Axios (for API integration)

## 📌 Features

- Create a new habit.
- Retrieve all habits.
- Retrieve a habit using its ID.
- Retrieve habits based on category.
- Update an existing habit.
- Delete a habit.
- Store habit information in a MySQL database.
- Connect the React frontend with the Spring Boot REST API.

## 📂 Project Structure

```text
HabitTracker/
│
├── src/main/java/com/project/habittracker/
│   │
│   ├── controller/
│   │   └── HabitController.java
│   │
│   ├── model/
│   │   └── HabitTracker.java
│   │
│   ├── repo/
│   │   └── HabitTrackerRepo.java
│   │
│   ├── service/
│   │   ├── HabitTrackerService.java
│   │   └── HabitTrackerServiceImpl.java
│   │
│   └── HabitTrackerApplication.java
│
├── src/main/resources/
│   └── application.properties
│
├── pom.xml
│
└── README.md
```

## 🗄️ Database Configuration

Database: MySQL

Table: `habittracker`

Configure your database connection in `application.properties`:

```properties
server.port=1110

spring.datasource.url=jdbc:mysql://localhost:3306/habit_tracker_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the database name and credentials with your actual MySQL configuration.

## 📋 Habit Entity Fields

| Field | Data Type | Description |
|---|---|---|
| habitId | Long | Unique habit ID |
| habitName | String | Name of the habit |
| description | String | Habit description |
| category | String | Habit category |
| frequency | String | Daily, Weekly, etc. |
| startDate | LocalDate | Habit starting date |
| targetCount | Integer | Target count |
| completedCount | Integer | Completed count |
| status | String | Current habit status |
| createdAt | LocalDateTime | Habit creation date and time |

## 🔗 REST API Endpoints

Base URL:

```text
http://localhost:1110/habit
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new habit |
| GET | `/getHabits` | Retrieve all habits |
| GET | `/getHabit/{habitId}` | Retrieve habit by ID |
| GET | `/getHabit/cat/{category}` | Retrieve habits by category |
| PUT | `/update/{habitId}` | Update an existing habit |
| DELETE | `/del/{habitId}` | Delete a habit |
| GET | `/hello` | Test API connectivity |

## 🧪 API Testing – Postman

### 1. Create Habit

**Method:** POST

```text
http://localhost:1110/habit/create
```

Request Body:

```json
{
    "habitName": "Reading Books",
    "description": "Read Java programming books daily",
    "category": "Education",
    "frequency": "Daily",
    "startDate": "2026-12-13",
    "targetCount": 30,
    "completedCount": 5,
    "status": "In Progress",
    "createdAt": "2026-12-13T09:00:00"
}
```

### 2. Get All Habits

**Method:** GET

```text
http://localhost:1110/habit/getHabits
```

### 3. Get Habit By ID

**Method:** GET

```text
http://localhost:1110/habit/getHabit/1
```

### 4. Get Habits By Category

**Method:** GET

```text
http://localhost:1110/habit/getHabit/cat/Education
```

### 5. Update Habit

**Method:** PUT

```text
http://localhost:1110/habit/update/1
```

Request Body:

```json
{
    "habitName": "Reading Technical Books",
    "description": "Read technical books for 1 hour daily",
    "category": "Education",
    "frequency": "Daily",
    "startDate": "2026-12-13",
    "targetCount": 30,
    "completedCount": 10,
    "status": "In Progress",
    "createdAt": "2026-12-13T09:00:00"
}
```

### 6. Delete Habit

**Method:** DELETE

```text
http://localhost:1110/habit/del/1
```

### 7. Test API

**Method:** GET

```text
http://localhost:1110/habit/hello
```

Expected Response:

```text
Spring is more simple
```

## ⚛️ React Frontend Integration

The React frontend communicates with the Spring Boot backend through REST API endpoints.

Example Axios request:

```javascript
import axios from "axios";

const API_URL = "http://localhost:1110/habit";

// Get all habits
export const getAllHabits = () => {
    return axios.get(`${API_URL}/getHabits`);
};

// Create a habit
export const createHabit = (habit) => {
    return axios.post(`${API_URL}/create`, habit);
};

// Get habit by ID
export const getHabitById = (id) => {
    return axios.get(`${API_URL}/getHabit/${id}`);
};

// Delete habit
export const deleteHabit = (id) => {
    return axios.delete(`${API_URL}/del/${id}`);
};
```

**Note:** If React and Spring Boot run on different ports, configure CORS in Spring Boot to allow requests from your React frontend.

## ▶️ How to Run the Project

### Backend

1. Clone or download the project.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Configure MySQL in `application.properties`.
4. Make sure MySQL is running.
5. Update Maven dependencies.
6. Run `HabitTrackerApplication.java`.
7. Test the REST API using Postman.

### Frontend

1. Install Node.js and npm.
2. Create a React application.
3. Install Axios:

```bash
npm install axios
```

4. Connect React components to the Spring Boot API.
5. Start the React development server:

```bash
npm start
```

## 🔮 Future Enhancements

- User registration and login.
- JWT-based authentication.
- Dashboard with habit progress.
- Daily habit completion tracking.
- Habit reminders and notifications.
- Search and filtering.
- Data visualization using charts.
- Form validation and exception handling.

## 👨‍💻 Author

Developed as a Java Full Stack development project to practice REST API development, Spring Boot, Spring Data JPA, MySQL, and React integration.
