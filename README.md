```markdown
# MusicStream Full-Stack Application

A comprehensive music streaming application built with Angular and Spring Boot, featuring user authentication, music library management, and an integrated audio player.

## 🎵 Project Overview

MusicStream is a full-stack web application that allows users to manage and stream their local music collection. The application supports complete CRUD operations for tracks, role-based access control, and real-time audio playback with an intuitive user interface.

## 🚀 Tech Stack

### Frontend
- **Angular 17+** - Modern web framework
- **NgRx** - State management with Redux pattern
- **RxJS** - Reactive programming
- **Bootstrap/Tailwind CSS** - UI styling
- **TypeScript** - Type-safe development

### Backend
- **Spring Boot 3.2+** - Java backend framework
- **Spring Security + JWT** - Authentication & Authorization
- **Spring Data JPA** - Database abstraction
- **PostgreSQL** - Relational database
- **Maven** - Dependency management

### DevOps
- **Docker & Docker Compose** - Containerization
- **GitHub Actions** - CI/CD pipeline
- **Nginx** - Frontend web server

## 📋 Features

### Core Features
- ✅ **Track Management (CRUD)**
  - Create, Read, Update, Delete tracks
  - Upload audio files (MP3, WAV, OGG - max 10MB)
  - Track metadata: title, artist, description, category, duration
  - Optional cover images (PNG, JPEG)

- ✅ **Audio Player**
  - Play, Pause, Next, Previous controls
  - Volume control
  - Progress bar with seek functionality
  - Real-time playback state management

- ✅ **User Authentication**
  - JWT-based authentication
  - Role-based access (ADMIN, USER)
  - Secure password hashing

- ✅ **Library Management**
  - Search and filter tracks
  - Category-based organization
  - Paginated track listing

### Bonus Features
- ⭐ Admin dashboard for track management
- ⭐ User registration and login pages
- ⭐ Lyrics API integration
- ⭐ Drag & drop track reordering

## 🏗️ Project Structure

```
musicstream-fullstack/
├── backend/                     # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/musicstream/
│   │   │   │   ├── config/     # Security, CORS, JWT config
│   │   │   │   ├── controller/ # REST API endpoints
│   │   │   │   ├── service/    # Business logic
│   │   │   │   ├── repository/ # Data access layer
│   │   │   │   ├── entity/     # JPA entities
│   │   │   │   ├── dto/        # Data Transfer Objects
│   │   │   │   └── security/   # JWT utilities
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/               # Unit & integration tests
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/                    # Angular application
│   ├── src/
│   │   ├── app/
│   │   │   ├── core/           # Singleton services
│   │   │   │   ├── guards/     # Route guards
│   │   │   │   ├── interceptors/ # HTTP interceptors
│   │   │   │   └── services/   # Core services
│   │   │   ├── shared/         # Shared components
│   │   │   │   ├── components/
│   │   │   │   ├── pipes/
│   │   │   │   └── validators/
│   │   │   ├── features/       # Feature modules
│   │   │   │   ├── auth/       # Authentication
│   │   │   │   ├── library/    # Track library
│   │   │   │   └── admin/      # Admin panel
│   │   │   └── store/          # NgRx state management
│   │   │       ├── actions/
│   │   │       ├── reducers/
│   │   │       ├── effects/
│   │   │       └── selectors/
│   │   └── environments/
│   ├── Dockerfile
│   ├── nginx.conf
│   └── package.json
│
├── docker-compose.yml
├── .github/
│   └── workflows/
│       └── ci-cd.yml
├── README.md
└── .gitignore
```

## 🛠️ Installation & Setup

### Prerequisites
- **Node.js** 18+ and npm
- **Java JDK** 17+
- **Docker** and Docker Compose
- **PostgreSQL** 15+ (if running locally)
- **Git**

### Option 1: Docker (Recommended)

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/musicstream-fullstack.git
cd musicstream-fullstack
```

2. **Start all services**
```bash
docker-compose up -d
```

3. **Access the application**
- Frontend: http://localhost:4200
- Backend API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

4. **Stop services**
```bash
docker-compose down
```

### Option 2: Manual Setup

#### Backend Setup
```bash
cd backend

# Install dependencies and run tests
./mvnw clean install

# Run the application
./mvnw spring-boot:run
```

The backend will start on `http://localhost:8080`

#### Frontend Setup
```bash
cd frontend

# Install dependencies
npm install

# Start development server
ng serve
```

The frontend will start on `http://localhost:4200`

#### Database Setup
```bash
# Create PostgreSQL database
createdb musicstream

# Update application.properties with your database credentials
spring.datasource.url=jdbc:postgresql://localhost:5432/musicstream
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## 🔧 Configuration

### Environment Variables

#### Backend (`application.properties`)
```properties
# Database
spring.datasource.url=jdbc:postgresql://postgres:5432/musicstream
spring.datasource.username=admin
spring.datasource.password=admin123

# JWT
jwt.secret=your-256-bit-secret-key-change-this-in-production
jwt.expiration=86400000

# File Upload
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# CORS
cors.allowed-origins=http://localhost:4200
```

#### Frontend (`src/environments/environment.ts`)
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'
};
```

## 🧪 Testing

### Backend Tests
```bash
cd backend

# Run all tests
./mvnw test

# Run with coverage report
./mvnw test jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

### Frontend Tests
```bash
cd frontend

# Run unit tests
npm test

# Run tests with coverage
npm test -- --code-coverage

# Run tests in headless mode (CI)
npm test -- --watch=false --browsers=ChromeHeadless

# Run end-to-end tests
npm run e2e
```

## 📡 API Endpoints

### Authentication
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register new user | No |
| POST | `/api/auth/login` | Login user | No |

### Tracks
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/tracks` | Get all tracks (paginated) | No |
| GET | `/api/tracks/{id}` | Get track by ID | No |
| POST | `/api/tracks` | Create new track | ADMIN |
| PUT | `/api/tracks/{id}` | Update track | ADMIN |
| DELETE | `/api/tracks/{id}` | Delete track | ADMIN |
| GET | `/api/tracks/search?q={query}` | Search tracks | No |
| GET | `/api/tracks/category/{category}` | Get tracks by category | No |

### Files
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/files/upload` | Upload audio file | ADMIN |
| GET | `/api/files/audio/{filename}` | Stream audio file | No |
| POST | `/api/files/cover/upload` | Upload cover image | ADMIN |

### Users (Admin Only)
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/users` | Get all users | ADMIN |
| DELETE | `/api/users/{id}` | Delete user | ADMIN |

## 👥 Default Users

### Admin Account
- **Email:** admin@musicstream.com
- **Password:** admin123
- **Role:** ADMIN

### Regular User Account
- **Email:** user@musicstream.com
- **Password:** user123
- **Role:** USER

## 🎨 Frontend Architecture

### NgRx State Management

#### Store Structure
```typescript
interface AppState {
  tracks: TrackState;
  player: PlayerState;
  auth: AuthState;
}
```

#### Key Actions
```typescript
// Track Actions
loadTracks();
loadTracksSuccess({ tracks });
createTrack({ track });
deleteTrack({ id });

// Player Actions
selectTrack({ trackId });
playTrack();
pauseTrack();
nextTrack();
previousTrack();
setVolume({ volume });

// Auth Actions
login({ credentials });
loginSuccess({ token, user });
logout();
```

### Lazy Loading Routes
```typescript
const routes: Routes = [
  { path: '', redirectTo: '/library', pathMatch: 'full' },
  {
    path: 'library',
    loadChildren: () => import('./features/library/library.module')
      .then(m => m.LibraryModule)
  },
  {
    path: 'admin',
    loadChildren: () => import('./features/admin/admin.module')
      .then(m => m.AdminModule),
    canActivate: [AuthGuard, AdminGuard]
  },
  {
    path: 'auth',
    loadChildren: () => import('./features/auth/auth.module')
      .then(m => m.AuthModule)
  }
];
```

## 🔒 Security Features

- **JWT Authentication** - Stateless token-based auth
- **Password Hashing** - BCrypt encryption
- **CORS Protection** - Configured allowed origins
- **Role-based Access Control** - ADMIN and USER roles
- **HTTP-only Cookies** - Secure token storage (optional)
- **Input Validation** - Frontend and backend validation
- **SQL Injection Protection** - JPA parameterized queries
- **XSS Protection** - Angular sanitization

## 📊 Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Tracks Table
```sql
CREATE TABLE tracks (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(50) NOT NULL,
    artist VARCHAR(100) NOT NULL,
    description VARCHAR(200),
    category VARCHAR(50) NOT NULL,
    file_url VARCHAR(255) NOT NULL,
    cover_image_url VARCHAR(255),
    duration INTEGER,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    uploaded_by BIGINT REFERENCES users(id)
);
```

## 🚀 Deployment

### Production Build

#### Frontend
```bash
cd frontend
ng build --configuration production
```

#### Backend
```bash
cd backend
./mvnw clean package -DskipTests
```

### Docker Production
```bash
# Build production images
docker-compose -f docker-compose.prod.yml build

# Start production services
docker-compose -f docker-compose.prod.yml up -d
```

## 📝 Development Workflow

### Git Workflow
```bash
# Create feature branch
git checkout -b feat/add-playlist-feature

# Commit changes (conventional commits)
git commit -m "feat: add playlist creation endpoint"
git commit -m "fix: resolve CORS issue in auth controller"
git commit -m "test: add unit tests for track service"

# Push and create PR
git push origin feat/add-playlist-feature
```

### Commit Message Convention
- `feat:` - New feature
- `fix:` - Bug fix
- `test:` - Adding tests
- `docs:` - Documentation changes
- `refactor:` - Code refactoring
- `style:` - Code formatting
- `chore:` - Build/config changes

## 🐛 Troubleshooting

### Common Issues

**Issue: CORS errors**
```bash
# Solution: Check CORS configuration in SecurityConfig.java
# Ensure frontend URL is in allowed origins
```

**Issue: JWT token not working**
```bash
# Solution: Verify JWT secret in application.properties
# Check token expiration time
# Ensure Authorization header format: "Bearer <token>"
```

**Issue: File upload fails**
```bash
# Solution: Check file size limits in application.properties
# Verify MIME types are allowed
# Check disk space on server
```

**Issue: Database connection failed**
```bash
# Solution: Verify PostgreSQL is running
# Check database credentials
# Ensure database exists
```

## 📚 Documentation

- **API Documentation:** http://localhost:8080/swagger-ui.html
- **NgRx DevTools:** Install Redux DevTools browser extension
- **Postman Collection:** `/docs/postman_collection.json`

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feat/amazing-feature`)
3. Commit your changes (`git commit -m 'feat: add amazing feature'`)
4. Push to the branch (`git push origin feat/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com

## 🙏 Acknowledgments

- Angular Team for the amazing framework
- Spring Boot Team for the robust backend framework
- NgRx Team for state management solution
- Bootstrap/Tailwind for UI components

## 📞 Support

For support, email your.email@example.com or create an issue in the GitHub repository.

---

**Built with ❤️ using Angular & Spring Boot**
```