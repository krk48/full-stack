# Agrova Farming Connect - Full Stack Application

A modern platform connecting farmers and agricultural experts. Built with Java Spring Boot backend and React/Vite frontend.

## Project Structure

```
endsemproject-2/
├── backend/                 # Java Spring Boot backend
│   ├── src/                 # Java source code
│   ├── pom.xml             # Maven configuration
│   ├── schema.sql          # Database schema
│   └── mvnw.cmd            # Maven wrapper
├── farming-connect/         # React Vite frontend
│   ├── src/
│   ├── package.json
│   └── vite.config.js
├── start.ps1               # Windows startup script (PowerShell)
├── start.sh                # Unix/Linux/Mac startup script (Bash)
└── README.md               # This file
```

## Prerequisites

### Required Software

1. **Java 17+**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Or use: `brew install openjdk@17` (Mac) / `choco install openjdk` (Windows)

2. **Node.js 18+**
   - Download from: https://nodejs.org/
   - Or use: `brew install node` (Mac) / `choco install nodejs` (Windows)

3. **MySQL 8.0+** (or compatible)
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Or use: `brew install mysql` (Mac)
   - Windows: Download MySQL Community Server from official site

### MySQL Configuration

Default connection settings (can be modified in `backend/src/main/resources/application.properties`):
- **Host:** localhost
- **Port:** 3306
- **User:** root
- **Password:** 8374475014.Kk (change in production!)

### Optional: Environment Variables

Set these in your system environment to customize:
- `DB_URL` - Full database connection URL (overrides default)
- `JWT_SECRET` - Secret key for JWT tokens
- `JWT_EXPIRATION_MS` - Token expiration time (default: 24 hours)
- `PORT` - Backend server port (default: 8080)

## Quick Start (Automated)

### Windows (PowerShell)

```powershell
cd c:\endsemproject-2
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser -Force
.\start.ps1
```

Or directly in PowerShell:
```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope Process -Force; & 'c:\endsemproject-2\start.ps1'
```

### Unix/Linux/Mac (Bash)

```bash
cd /path/to/endsemproject-2
chmod +x start.sh
./start.sh
```

**Options for startup scripts:**
```bash
# Skip database initialization
./start.sh --no-db

# Skip backend build
./start.sh --no-build

# Set custom database host/port
./start.sh --db-host 192.168.1.100 --db-port 3307

# Set custom Java location
./start.sh --java-home /usr/lib/jvm/java-17-openjdk
```

## Manual Setup (Step by Step)

### 1. Ensure MySQL is Running

**Mac:**
```bash
brew services start mysql
mysql -u root -p  # Test connection
```

**Windows:**
```cmd
# Start from Services or:
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysqld.exe"
```

**Linux:**
```bash
sudo systemctl start mysql
sudo mysql -u root -p  # Test connection
```

### 2. Initialize Database

```bash
# Using MySQL CLI
mysql -u root -p < backend/schema.sql

# Enter password: 8374475014.Kk
```

### 3. Build Backend

```bash
cd backend

# Windows
.\mvnw.cmd clean package -DskipTests

# Unix/Linux/Mac
./mvnw clean package -DskipTests
```

### 4. Start Backend

```bash
cd backend

# Windows
.\mvnw.cmd spring-boot:run

# Unix/Linux/Mac
./mvnw spring-boot:run
```

Backend will run on: `http://localhost:8080/api`

### 5. Install Frontend Dependencies

```bash
cd farming-connect
npm install
```

### 6. Start Frontend Dev Server

```bash
cd farming-connect
npm run dev
```

Frontend will run on: `http://localhost:5173`

## API Endpoints

### Authentication
- `POST /api/auth/signup` - Register new user
- `POST /api/auth/login` - Login user
- `GET /api/auth/verify/:token` - Verify JWT token

### Farmer Posts
- `GET /api/farmer-posts` - Get all posts
- `GET /api/farmer-posts/user/:userId` - Get posts by user
- `POST /api/farmer-posts` - Create post (requires auth)
- `DELETE /api/farmer-posts/:postId` - Delete post (requires auth)

### Expert Posts
- `GET /api/expert-posts` - Get all posts
- `GET /api/expert-posts/user/:userId` - Get posts by user
- `POST /api/expert-posts` - Create post (requires auth)
- `DELETE /api/expert-posts/:postId` - Delete post (requires auth)

## Default Credentials

An admin user is created automatically on first backend startup:
- **Username:** admin
- **Email:** admin@agrova.local
- **Password:** admin123

⚠️ **Change this immediately in production!**

## Troubleshooting

### Backend Issues

#### JAVA_HOME Error
```
Error: JAVA_HOME not found
```
**Solution:**
```cmd
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17

# Linux/Mac
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
```

#### Port Already in Use
```
Address already in use: 8080
```
**Solution (Windows):**
```cmd
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

**Solution (Unix/Linux):**
```bash
lsof -i :8080
kill -9 <PID>
```

#### MySQL Connection Failed
```
Can't connect to MySQL server
```
**Solutions:**
1. Verify MySQL is running
2. Check credentials in `application.properties`
3. Ensure database exists: `mysql -u root -p -e "SHOW DATABASES;"`
4. Run schema.sql to initialize: `mysql -u root -p < backend/schema.sql`

### Frontend Issues

#### Port 5173 Already in Use
```
Port 5173 already in use
```
**Solution:**
```bash
# Kill the process using port 5173
# Windows
netstat -ano | findstr :5173
taskkill /PID <PID> /F

# Unix/Linux
lsof -i :5173
kill -9 <PID>
```

#### npm install Fails
```bash
# Clear npm cache
npm cache clean --force

# Delete node_modules
rm -rf node_modules

# Reinstall
npm install
```

#### CORS Errors
**Issue:** Frontend can't communicate with backend

**Solution:**
- Ensure backend is running on `http://localhost:8080`
- Check frontend is on `http://localhost:5173`
- Both URLs should be in CORS whitelist in `AppConfig.java`

## Building for Production

### Backend
```bash
cd backend
./mvnw clean package
# JAR will be in target/farming-backend-2.0.0.jar
```

### Frontend
```bash
cd farming-connect
npm run build
# Production files in dist/
```

## Development Notes

### Technology Stack

**Backend:**
- Java 17
- Spring Boot 3.3.4
- Spring Data JPA
- MySQL 8.0
- JWT (io.jsonwebtoken)
- Maven

**Frontend:**
- React 18
- Vite
- React Router v6
- Axios
- Tailwind CSS
- Lucide React (Icons)

### Code Structure

```
Backend:
  controller/     - REST endpoints
  service/        - Business logic
  model/          - JPA entities
  dto/            - Data transfer objects
  repository/     - Database access
  security/       - JWT handling
  config/         - Spring configuration

Frontend:
  components/     - React components
  pages/          - Page components
  utils/          - Helper functions (API, storage)
  assets/         - Static assets
```

### Key Features Implemented

✅ User authentication (Sign up, Login)
✅ JWT-based authorization
✅ Farmer posts with images
✅ Expert advice posts
✅ User roles (Farmer, Expert, Admin)
✅ CORS configuration
✅ Password hashing with BCrypt
✅ Database schema with proper relationships
✅ Responsive UI with Tailwind CSS
✅ Mobile-friendly design

## Database Schema

### users
- id: BIGINT (Primary Key)
- username: VARCHAR (Unique)
- email: VARCHAR (Unique)
- full_name: VARCHAR
- passwords: VARCHAR (Hashed)
- role: ENUM (FARMER, EXPERT, ADMIN)
- bio: TEXT
- created_at: BIGINT (Timestamp)

### farmer_posts
- id: BIGINT (Primary Key)
- user_id: BIGINT (Foreign Key)
- image_data: LONGTEXT
- caption: TEXT
- created_at: BIGINT
- updated_at: BIGINT

### expert_posts
- id: BIGINT (Primary Key)
- user_id: BIGINT (Foreign Key)
- title: VARCHAR
- content: LONGTEXT
- created_at: BIGINT
- updated_at: BIGINT

## Support & Documentation

For issues or questions:
1. Check the Troubleshooting section above
2. Review the code comments
3. Check Spring Boot documentation: https://spring.io/projects/spring-boot
4. React documentation: https://react.dev
5. Vite documentation: https://vitejs.dev

## License

This project is created for educational purposes.

## Contributing

Guidelines for contributing:
1. Ensure backend compiles without errors
2. Ensure frontend has no console errors
3. Test the full flow (signup → login → create post)
4. Update database schema if needed
5. Document any new endpoints

---

**Last Updated:** April 2026
**Status:** Production Ready ✅
