# Exam Duty Management System

A full-stack web application for managing exam invigilation assignments with automatic email notifications to faculty and students.

## Technologies Used

- **Frontend**: React.js with React Router
- **Backend**: Spring Boot 3.1.5
- **Database**: MySQL 8
- **Authentication**: JWT (JSON Web Tokens)
- **Email Service**: Spring Mail (SMTP)

## Features

### Admin Module
- Login with default credentials (admin/admin123)
- Protected routes with JWT authentication

### Subject Management
- Add Subject (id, name, code, year, sem, branch)
- View Subjects
- Delete Subject

### Student Management
- Add Student (rno, name, email, mobile, branch, section, year, sem, is_dropout)
- View Students
- Edit Student (year, sem, is_dropout, mobile)
- Delete Student

### Faculty Management
- Add Faculty (faculty_id, name, email, mobile, department)
- View Faculties
- Edit Faculty (Mobile)
- Delete Faculty

### Rooms Management
- Add Room (id, room_no, block_no, department)
- View Rooms
- Delete Room

### Dashboard - Invigilation Assignment
- Assign Invigilation (Subject, Faculty, Room, Date, Session, Time, Exam Type)
- Automatic email notifications:
  - Email sent to assigned faculty
  - Email sent to all students matching subject's branch, year, sem (excluding dropouts)
- View all invigilation assignments

## Project Structure

```
examduty/
├── backend/
│   ├── src/main/java/com/examduty/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── entity/          # JPA entities
│   │   ├── exception/       # Custom exceptions
│   │   ├── repository/      # JPA repositories
│   │   ├── service/         # Business logic
│   │   └── util/            # Utility classes
│   └── src/main/resources/
│       └── application.properties
├── frontend/
│   ├── src/
│   │   ├── components/      # React components
│   │   ├── config/          # Configuration files
│   │   ├── pages/           # Page components
│   │   ├── services/        # API services
│   │   ├── styles/          # CSS styles
│   │   └── utils/           # Utility functions
│   └── package.json
└── README.md
```

## Prerequisites

- Java 17 or higher
- Node.js 16 or higher
- MySQL 8 Server
- Maven 3.6+

## Setup Instructions

### Backend Setup

1. **Database Configuration**
   - Create a MySQL database (or it will be auto-created)
   - Update `backend/src/main/resources/application.properties` with your database credentials:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

2. **Email Configuration**
   - Update email settings in `application.properties`:
   ```properties
   spring.mail.username=your-email@gmail.com
   spring.mail.password=your-app-password
   ```
   - For Gmail, use an App Password (not your regular password)

3. **Build and Run**
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```
   - Backend will run on `http://localhost:8080`
   - API base URL: `http://localhost:8080/api`

### Frontend Setup

1. **Install Dependencies**
   ```bash
   cd frontend
   npm install
   ```

2. **Run Development Server**
   ```bash
   npm start
   ```
   - Frontend will run on `http://localhost:3000`

3. **Update API Configuration** (if needed)
   - Edit `frontend/src/config/api.js` to change API base URL

## Default Login Credentials

- **Username**: `admin`
- **Password**: `admin123`

## API Endpoints

### Admin
- `POST /api/admin/login` - Admin login

### Subjects
- `GET /api/subjects` - Get all subjects
- `GET /api/subjects/{id}` - Get subject by ID
- `POST /api/subjects` - Create subject
- `DELETE /api/subjects/{id}` - Delete subject

### Students
- `GET /api/students` - Get all students
- `GET /api/students/{id}` - Get student by ID
- `POST /api/students` - Create student
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Delete student

### Faculties
- `GET /api/faculties` - Get all faculties
- `GET /api/faculties/{id}` - Get faculty by ID
- `POST /api/faculties` - Create faculty
- `PUT /api/faculties/{id}` - Update faculty (mobile only)
- `DELETE /api/faculties/{id}` - Delete faculty

### Rooms
- `GET /api/rooms` - Get all rooms
- `GET /api/rooms/{id}` - Get room by ID
- `POST /api/rooms` - Create room
- `DELETE /api/rooms/{id}` - Delete room

### Invigilations
- `GET /api/invigilations` - Get all invigilations
- `GET /api/invigilations/{id}` - Get invigilation by ID
- `POST /api/invigilations` - Assign invigilation (sends emails automatically)

## Configuration Files

All configuration values are defined in:
- **Backend**: `backend/src/main/resources/application.properties`
- **Frontend**: `frontend/src/config/api.js`

## Features Highlights

- ✅ Responsive design with modern UI
- ✅ Form validation and error handling
- ✅ Consistent UI template across all pages
- ✅ Robust exception handling
- ✅ JWT-based authentication
- ✅ Automatic email notifications
- ✅ Student dropout exclusion in email notifications
- ✅ Follows Spring Boot best practices
- ✅ Follows React best practices

## Notes

- Email functionality requires valid SMTP configuration
- Default admin account is created automatically on first run
- Database tables are auto-created by Hibernate
- CORS is enabled for frontend-backend communication

## Troubleshooting

1. **Database Connection Issues**
   - Verify MySQL is running
   - Check database credentials in `application.properties`
   - Ensure database exists or auto-create is enabled

2. **Email Not Sending**
   - Verify SMTP credentials
   - For Gmail, ensure App Password is used
   - Check email service logs in console

3. **Frontend Not Connecting to Backend**
   - Verify backend is running on port 8080
   - Check API base URL in `frontend/src/config/api.js`
   - Ensure CORS is properly configured

## License

This project is developed for exam duty management purposes.

