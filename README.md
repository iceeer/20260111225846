# Property Management System

A comprehensive property management system built with Spring Boot, featuring user authentication, property management, payment processing, repair requests, and notice management.

## Features

- **User Authentication**
  - JWT-based authentication
  - User registration and login
  - Role-based access control (ADMIN, MANAGER, RESIDENT)

- **Property Management**
  - CRUD operations for properties
  - Property search and filtering
  - Property status tracking (vacant, occupied, rented, maintenance)

- **Payment Management**
  - Payment record management
  - Payment processing
  - Payment status tracking
  - Multiple payment types (property fee, parking fee, utilities, etc.)

- **Repair Request System**
  - Submit and manage repair requests
  - Assign repair tasks
  - Track repair progress
  - Priority-based handling

- **Notice Management**
  - Create and publish notices
  - Notice categorization
  - Active notice display
  - Notice expiry management

- **Additional Features**
  - Redis caching for improved performance
  - MySQL database integration
  - Swagger/OpenAPI documentation
  - Spring Boot Actuator health monitoring
  - Pagination support
  - Comprehensive unit tests
  - Load testing with JMeter

## Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL 8.0
- **Cache**: Redis 7
- **Security**: Spring Security + JWT
- **Documentation**: SpringDoc OpenAPI
- **Monitoring**: Spring Boot Actuator
- **Testing**: JUnit 5, Mockito
- **Load Testing**: Apache JMeter
- **Containerization**: Docker
- **Orchestration**: Kubernetes

## Prerequisites

- JDK 17 or higher
- Maven 3.8 or higher
- MySQL 8.0
- Redis 7
- Docker (optional)
- Kubernetes cluster (optional)
- Apache JMeter (for load testing)

## Quick Start

### 1. Clone the repository

```bash
git clone <repository-url>
cd 20260111225846
```

### 2. Configure Database

Create a MySQL database:

```sql
CREATE DATABASE property_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Update `src/main/resources/application.yml` with your database credentials:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/property_management
    username: your_username
    password: your_password
```

### 3. Start Redis

```bash
# Using Docker
docker run -d -p 6379:6379 redis:7-alpine

# Or install Redis locally
redis-server
```

### 4. Build and Run

```bash
# Build the project
mvn clean package

# Run the application
java -jar target/property-management-system-1.0.0.jar
```

Or using Maven:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 5. Access API Documentation

Open `http://localhost:8080/swagger-ui.html` in your browser to explore the API documentation.

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - User login
- `POST /api/auth/refresh` - Refresh JWT token

### Properties
- `GET /api/properties` - Get all properties (with pagination)
- `POST /api/properties` - Create a new property (ADMIN/MANAGER)
- `GET /api/properties/{id}` - Get property by ID
- `PUT /api/properties/{id}` - Update property (ADMIN/MANAGER)
- `DELETE /api/properties/{id}` - Delete property (ADMIN/MANAGER)
- `GET /api/properties/search` - Search properties with filters

### Payments
- `GET /api/payments` - Get all payments (with pagination)
- `POST /api/payments` - Create a new payment (ADMIN/MANAGER)
- `GET /api/payments/{id}` - Get payment by ID
- `PUT /api/payments/{id}` - Update payment (ADMIN/MANAGER)
- `POST /api/payments/{id}/pay` - Process payment
- `DELETE /api/payments/{id}` - Delete payment (ADMIN/MANAGER)

### Repair Requests
- `GET /api/repairs` - Get all repair requests (with pagination)
- `POST /api/repairs` - Create a new repair request
- `GET /api/repairs/{id}` - Get repair request by ID
- `PUT /api/repairs/{id}` - Update repair request (ADMIN/MANAGER)
- `POST /api/repairs/{id}/assign` - Assign repair request (ADMIN/MANAGER)
- `POST /api/repairs/{id}/complete` - Complete repair request (ADMIN/MANAGER)
- `POST /api/repairs/{id}/cancel` - Cancel repair request
- `DELETE /api/repairs/{id}` - Delete repair request (ADMIN/MANAGER)

### Notices
- `GET /api/notices` - Get all notices (with pagination)
- `GET /api/notices/active` - Get active/published notices
- `POST /api/notices` - Create a new notice (ADMIN/MANAGER)
- `GET /api/notices/{id}` - Get notice by ID
- `PUT /api/notices/{id}` - Update notice (ADMIN/MANAGER)
- `DELETE /api/notices/{id}` - Delete notice (ADMIN/MANAGER)

### Health Monitoring
- `GET /actuator/health` - Application health status
- `GET /actuator/metrics` - Application metrics
- `GET /actuator/prometheus` - Prometheus metrics

## Docker Deployment

### Using Docker Compose (Recommended for development)

```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f app

# Stop all services
docker-compose down
```

This will start:
- MySQL database on port 3306
- Redis cache on port 6379
- Property Management System on port 8080
- Prometheus on port 9090
- Grafana on port 3000

### Build Docker Image Manually

```bash
# Build the image
docker build -t property-management:1.0.0 .

# Run the container
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/property_management \
  -e SPRING_DATASOURCE_USERNAME=your_username \
  -e SPRING_DATASOURCE_PASSWORD=your_password \
  -e SPRING_REDIS_HOST=host.docker.internal \
  property-management:1.0.0
```

## Kubernetes Deployment

### Deploy to Kubernetes

```bash
# Make the script executable
chmod +x k8s/deploy.sh

# Run the deployment script
./k8s/deploy.sh
```

Or manually:

```bash
# Create namespace
kubectl apply -f k8s/namespace.yaml

# Create secrets and configmaps
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/configmap.yaml

# Deploy dependencies
kubectl apply -f k8s/mysql-deployment.yaml
kubectl apply -f k8s/redis-deployment.yaml

# Deploy application
kubectl apply -f k8s/deployment.yaml

# Check status
kubectl get pods -n property-system
kubectl get services -n property-system
```

### Access the Application

Get the external IP:

```bash
kubectl get service property-management-service -n property-system
```

## Testing

### Run Unit Tests

```bash
mvn test
```

### Run Load Tests

See `stress-test/README.md` for detailed instructions.

Quick start:

```bash
# On Windows
stress-test\run-load-test.bat

# On Linux/Mac
chmod +x stress-test/run-load-test.sh
./stress-test/run-load-test.sh
```

## Configuration

### Application Properties

Main configuration file: `src/main/resources/application.yml`

Key configuration options:
- Server port
- Database connection
- Redis connection
- JWT settings
- Cache configuration
- Actuator endpoints
- Logging levels

### Environment Variables

You can override configuration using environment variables:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `SPRING_REDIS_HOST`
- `SPRING_REDIS_PORT`
- `JWT_SECRET`
- `JWT_EXPIRATION`

## Monitoring

### Actuator Endpoints

- Health: `http://localhost:8080/actuator/health`
- Metrics: `http://localhost:8080/actuator/metrics`
- Prometheus: `http://localhost:8080/actuator/prometheus`

### Grafana Dashboard

Access Grafana at `http://localhost:3000` (default credentials: admin/admin)

## Project Structure

```
src/
├── main/
│   ├── java/com/property/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── exception/      # Custom exceptions
│   │   ├── model/          # JPA entities
│   │   ├── repository/     # JPA repositories
│   │   ├── security/       # Security configuration
│   │   ├── service/        # Service interfaces
│   │   └── util/           # Utility classes
│   └── resources/
│       └── application.yml
└── test/
    └── java/com/property/
        ├── controller/      # Controller tests
        ├── repository/     # Repository tests
        └── service/        # Service tests
k8s/                       # Kubernetes manifests
stress-test/              # Load testing scripts
```

## Mini Game

A built-in Pac-Man mini game is available at:

- `GET /pacman.html`

Open `http://localhost:8080/pacman.html` after starting the application.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## License

MIT License

## Support

For issues and questions, please open an issue in the repository.
