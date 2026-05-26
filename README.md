# Notes Application

A full-stack Notes Management web application built using **React.js**, **Spring Boot**, and **MySQL** that allows users to create, manage, update, and delete notes efficiently through a simple and user-friendly interface.

## Problem Solved
Managing important notes manually across different platforms can be inconvenient and time-consuming. This application provides a centralized digital solution for storing, organizing, and managing notes quickly and efficiently.

---

## Features

- Create new notes
- View all saved notes
- Update existing notes
- Delete notes
- Persistent data storage using MySQL
- Real-time frontend-backend communication
- Simple and responsive user interface

---

## Tech Stack

### Frontend
- React.js
- Vite
- Axios
- CSS

### Backend
- Spring Boot
- Spring Web
- Spring Data JPA

### Database
- MySQL Workbench

---

## Project Structure

### Backend
```bash
backend/
│
├── src/main/java/com/notesapp
│   ├── Controller
│   │   └── NotesController.java
│   │
│   ├── Entity
│   │   └── Note.java
│   │
│   ├── Repository
│   │   └── NoteRepository.java
│   │
│   ├── Service
│   │   └── NotesService.java
│   │
│   └── NotesApplication.java
│
└── src/main/resources
    └── application.properties
```

### Frontend
```bash
frontend/
│
├── src
│   ├── components
│   │   ├── NoteForm.jsx
│   │   └── NoteCard.jsx
│   │
│   ├── services
│   │   └── api.js
│   │
│   ├── App.jsx
│   └── App.css
```

---

## Database Configuration

Create database:

```sql
CREATE DATABASE notes_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/notes_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Installation & Setup

### Clone Repository
```bash
git clone https://github.com/YOUR_USERNAME/notes-app.git
cd notes-app
```

---

### Backend Setup
```bash
cd backend
mvn spring-boot:run
```

Runs on:
```bash
http://localhost:8080
```

---

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

Runs on:
```bash
http://localhost:5173
```

---

## Screenshot 

<img width="1919" height="962" alt="image" src="https://github.com/user-attachments/assets/5311ccd1-ce21-4d26-b80c-ad7c3d9facdb" />

## Author

**Vishnu Nair**

GitHub: https://github.com/Vishnu-2335
