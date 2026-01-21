# Order Management System

Full-stack application for managing orders with Java Spring Boot backend and Vue.js frontend.

## Project Structure

```
web-development-api-pradipta/
├── backend/                  # Spring Boot API (port 8089)
│   ├── src/
│   ├── pom.xml
│   └── README.md
├── frontend/                 # Vue.js 3 Frontend (port 5173)
│   ├── src/
│   ├── package.json
│   └── README.md
└── README.md               # This file
```

## Prerequisites

- **Java 21+** - For backend
- **Maven 3.6+** - Included (mvnw)
- **Node.js 16+** - For frontend
- **npm** - For frontend

## Quick Start

### 1. Start Backend

```bash
cd web-development-api-pradipta

# Build and run backend
./mvnw spring-boot:run
```

Backend will run on **http://localhost:8089**

Verify backend is running:
```bash
curl http://localhost:8089/api/orders
```

### 2. Start Frontend

Open a **new terminal**:

```bash
cd web-development-api-pradipta/frontend

# Install dependencies (first time only)
npm install

# Run frontend
npm run dev
```

Frontend will run on **http://localhost:5173**

### 3. Access Application

Open browser: **http://localhost:5173**

## Available Scripts

### Backend

```bash
# Build
./mvnw clean install

# Run
./mvnw spring-boot:run

# Run tests
./mvnw test

# Package
./mvnw package
```

### Frontend

```bash
cd frontend

# Install dependencies
npm install

# Development server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

## API Documentation

### Base URL
```
http://localhost:8089/api
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/orders` | Create new order |
| GET | `/orders` | List all orders (paginated) |
| GET | `/orders/{id}` | Get order detail |
| PUT | `/orders/{id}` | Update order |
| DELETE | `/orders/{id}` | Cancel order |

### Example Request

```bash
curl -X POST http://localhost:8089/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "itemName": "Laptop",
    "amount": 150000.00
  }'
```

## H2 Database Console

Access H2 console at: **http://localhost:8089/h2-console**

- **JDBC URL**: `jdbc:h2:mem:orderdb`
- **Username**: `sa`
- **Password**: (empty)

## Troubleshooting

### Backend Issues

**Port 8089 already in use:**
```bash
# Find and kill process on port 8089 (Mac/Linux)
lsof -ti:8089 | xargs kill -9

# Or change port in application.properties:
server.port=8090
```

**Maven build fails:**
```bash
# Clean and rebuild
./mvnw clean install -U
```

### Frontend Issues

**Port 5173 already in use:**
```bash
# Kill process on port 5173 (Mac/Linux)
lsof -ti:5173 | xargs kill -9
```

**npm install fails with SSL error:**
```bash
npm config set strict-ssl false
npm install
```

**CORS error:**
- Make sure backend is running on port 8089
- Check CORS config in `backend/src/.../config/CorsConfig.java`

**Frontend can't connect to backend:**
1. Verify backend is running: `curl http://localhost:8089/api/orders`
2. Check browser console for errors
3. Verify CORS configuration

### Common Issues

**"Failed to fetch orders":**
- Backend not running
- Wrong backend URL
- CORS configuration issue

**"Cannot find module":**
- Run `npm install` in frontend directory

**Java version mismatch:**
- Verify Java 21+ is installed: `java -version`
- Update JAVA_HOME if needed

## Development Workflow

1. Start backend first (port 8089)
2. Start frontend second (port 5173)
3. Open http://localhost:5173 in browser
4. Make changes - frontend auto reloads
5. Backend changes require manual restart

## Tech Stack

### Backend
- Java 21
- Spring Boot 3.3.5
- Spring Data JPA
- H2 Database (in memory)
- Lombok
- Maven

### Frontend
- Vue 3 (Composition API)
- Vue Router
- Axios
- Vite
- JavaScript

## Features

- ✅ Create, read, update, cancel orders
- ✅ Paginated order list
- ✅ Order status tracking (CREATED, UPDATED, CANCELLED)
- ✅ Responsive UI
- ✅ Realtime pagination with page numbers
- ✅ Inmemory database with sample data
- ✅ Global exception handling

## Sample Data

Backend automatically seeds 3 orders on startup:
- Pradipta - Laptop (150,000.00) - CREATED
- Dwi - Smartphone (250,000.00) - CREATED
- Haryadi - Tablet (500,000.00) - CANCELLED


## Trade-offs

1. **H2 In-Memory Database** - Data is lost when application stops. Good for dev/testing, needs migration to PostgreSQL/Oracle for production.

2. **BigDecimal for Amount** - More precise for monetary values than double/float, but requires more code for arithmetic operations.

3. **Soft Delete** - Orders are cancelled (status change) not physically deleted. Maintains audit trail but increases database size over time.

4. **Global Exception Handler** - Consistent error responses but requires additional setup compared to Spring Boot defaults.

5. **Default Pagination** - Prevents performance issues with large datasets, adds client complexity.

6. **Class level @Transactional** - All service methods are transactional by default. Simple but may need optimization for read heavy operations.

7. **CORS Configuration** - Allows all origins in dev mode. Must be restricted for production security.

## Remaining Improvements

### High Priority
- Add validation annotations (@NotNull, @NotBlank, @Positive) with proper error messages
- Add comprehensive unit & integration tests (service, controller, repository layers)
- Add API documentation with Swagger/OpenAPI
- Implement proper request validation with @Valid annotation
- Add database migration support (Flyway/Liquibase)

### Medium Priority
- Add Spring Security with JWT/OAuth2 authentication
- Implement filtering & search (by customer name, status, date range)
- Add request logging and monitoring
- Add response caching for frequently accessed orders
- Implement rate limiting for API endpoints
- Add health check endpoints (Spring Boot Actuator)

### Low Priority
- Migrate to PostgreSQL/MySQL for production database
- Add Docker support (Dockerfile & docker compose)
- Set up CI/CD pipeline (GitHub Actions, GitLab CI)
- Add internationalization (i18n) for error messages
- Implement audit logging for data changes
- Add metrics and monitoring (Prometheus, Grafana)
- Implement backup and restore strategies

## Postman Collection

Postman collection is included in this project.

## Production Considerations

**This setup is for testing only**

For production:
- Migrate from H2 to PostgreSQL/MySQL
- Add Spring Security
- Add API documentation (Swagger)
- Add unit & integration tests
- Add environment specific configurations
- Use production build for frontend
- Set up CI/CD pipeline

## License

For test purposes.

## Author

Pradipta Dwi Haryadi