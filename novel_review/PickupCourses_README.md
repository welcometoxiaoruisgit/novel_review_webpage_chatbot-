# PickupCourses

PickupCourses is an online course management platform designed to provide an integrated solution for students, teachers, and administrators, encompassing course recommendations, user management, messaging, and personal information management. This project adopts a modern frontend-backend separation architecture to deliver a stable, secure, and user-friendly experience.

## Table of Contents

- [Introduction](#introduction)
- [Installation](#installation)
- [Usage](#usage)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Contribution](#contribution)
- [License](#license)

## Introduction

PickupCourses is an online course management platform that provides an integrated solution for students, teachers, and administrators. It includes features such as course recommendations, user management, messaging, and personal information management, aiming to deliver a stable, secure, and easy-to-use learning management platform.

## Installation

### Frontend Project

1. Navigate to the project directory and install dependencies:
   ```bash
   cd vue-course
   npm install
   ```

2. Run the frontend project:
   ```bash
   npm run dev
   ```

### Backend Project

1. Configure the database:
   Set up MySQL connection details in the `application.yml` file.

2. Install dependencies and run the backend service:
   ```bash
   mvn install
   mvn spring-boot:run
   ```

## Usage

### Frontend

1. Start the development server:
   ```bash
   npm run dev
   ```

2. Open your browser and visit [http://localhost:5173](http://localhost:5173).

### Backend

1. Start the backend service:
   ```bash
   mvn spring-boot:run
   ```

2. The backend service is accessible at [http://localhost:8080](http://localhost:8080).

3. Ensure that the MySQL service is running and correctly configured in `application.yml`.

4. Initialize the database by running the `schema.sql` and `data.sql` scripts provided in the project.

## Features

- Course Management: Supports adding, editing, deleting, and viewing courses.
- User Management: Includes features for user registration, login, and personal information updates.
- Course Recommendations: Recommends courses based on user interests or learning history.
- Messaging Feature: Supports real-time messaging between users.
- User Records: Logs user activities and comments.

## Tech Stack

- Frontend: Vue.js, Vite, JavaScript, CSS
- Backend: Spring Boot, Spring Security, JWT, Maven
- Database: MySQL

### Libraries and Versions

#### Frontend
- Vue.js: 3.2.0
- Vite: 2.6.4
- Axios: 0.21.1

#### Backend
- Spring Boot: 3.3.3
- Spring Security: 3.3.3
- MySQL Connector: 8.0.30
- JWT: 0.11.2

## Contribution

Contributions are welcome! Please fork this repository and submit a Pull Request. You can also open an issue to report bugs or suggest new features.

## License

This project is licensed under the [MIT License](LICENSE).
