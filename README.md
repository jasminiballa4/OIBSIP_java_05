# 📚 Digital Library Management System — Java Console App

OIBSIP Java Internship | Task 5

A console-based Digital Library Management System built in Java with two separate modules — Admin and User — each with their own login and features.

## Classes

| Class | Purpose |
|-------|---------|
| `Book.java` | Stores book details and issue status |
| `Member.java` | Stores member profile and password |
| `Library.java` | Central data store for all books and members |
| `AdminModule.java` | Full admin control — add, update, delete, issue, return |
| `UserModule.java` | User access — view, search, browse, issue, return, email |
| `Main.java` | Entry point — login and routing |

## Features

### Admin Module
- View all books and members
- Add, update, delete books
- Add, delete members
- Issue book to a member
- Accept book return

### User Module
- View all available books
- Search book by title keyword
- Browse books by category
- Issue a book to themselves
- Return a book
- Send email query to library

## How to Run

**Step 1 — Compile all**
```
javac *.java
```

**Step 2 — Run**
```
java Main
```

## Demo Credentials

| Role | ID | Password |
|------|----|----------|
| Admin | admin | admin123 |
| Member | M001 | pass123 |
| Member | M002 | pass456 |

## Tech Used

- Java 21
- OOP with 6 classes
- Console-based (no external libraries)

---

Built as part of OIBSIP Java Development Internship — Task 5: Digital Library Management System
