# Rent Management System - Full Stack Web Application

A complete property management and rent collection system built with React.js frontend and Spring Boot backend.

## Features

- **User Authentication**: Secure login and registration with JWT tokens
- **Property Management**: Create, read, update, and delete rental properties
- **Tenant Management**: Manage tenant information and associations
- **Payment Tracking**: Track rent payments with status updates
- **Dashboard**: Overview of properties, tenants, and payment statistics
- **Dark/Light Theme**: Toggle between dark and light themes
- **Responsive Design**: Works on desktop and mobile devices

## Tech Stack

### Frontend
- **React 19** - Modern UI framework
- **Context API** - State management
- **CSS3** - Styling with theme support
- **Fetch API** - HTTP client for API communication

### Backend
- **Spring Boot 3.1.6** - Web framework
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - Database ORM
- **JWT (JJWT)** - Token-based authentication
- **H2 Database** - Development (in-memory)
- **PostgreSQL** - Production ready

### Architecture

```
┌─────────────────┐          ┌──────────────────┐
│   React App     │          │  Spring Boot API │
│  (Port 3000)    │◄────────►│  (Port 8080)     │
│                 │ HTTP/API │                  │
└─────────────────┘          └────────┬─────────┘
                                      │
                            ┌─────────▼─────────┐
                            │  H2/PostgreSQL    │
                            │    Database       │
                            └───────────────────┘
```

## Quick Start

### Prerequisites
- Node.js v16+
- Java 17 (OpenJDK)
- Maven 3.9+

### Backend Setup

```bash
# Navigate to backend directory
cd spring-backend

# Build the project
mvn clean install -DskipTests

# Run with H2 database (development)
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Access H2 console at: http://localhost:8080/h2-console
```

### Frontend Setup

```bash
# Navigate to frontend directory
cd my-app

# Install dependencies
npm install

# Start development server
npm start

# Application runs at: http://localhost:3000
```

### Quick Start Scripts

Windows users can use the provided batch scripts:
- `start-backend.bat` - Starts the Spring Boot backend
- `start-frontend.bat` - Starts the React frontend

## Project Structure

### Backend (spring-backend/)
```
src/main/java/com/example/rentmanagement/
├── controller/              # REST API Endpoints
│   ├── AuthController.java
│   ├── PropertyController.java
│   ├── TenantController.java
│   ├── PaymentController.java
│   └── DashboardController.java
├── service/                 # Business Logic
│   ├── AuthService.java
│   ├── PropertyService.java
│   ├── TenantService.java
│   └── PaymentService.java
├── entity/                  # JPA Entities
│   ├── Owner.java
│   ├── Property.java
│   ├── Tenant.java
│   └── Payment.java
├── repository/              # Data Access
│   ├── OwnerRepository.java
│   ├── PropertyRepository.java
│   ├── TenantRepository.java
│   └── PaymentRepository.java
├── dto/                     # Data Transfer Objects
├── security/                # JWT & Authentication
│   ├── JwtTokenProvider.java
│   ├── OwnerPrincipal.java
│   └── SecurityConfig.java
└── config/                  # Configuration
    └── CorsConfig.java
```

### Frontend (my-app/)
```
src/
├── components/
│   ├── Auth/                # Authentication components
│   │   ├── LoginForm.js
│   │   └── RegisterForm.js
│   ├── Layout/              # Layout components
│   │   ├── Sidebar.js
│   │   └── Topbar.js
│   ├── Dashboard/           # Dashboard components
│   │   ├── OverviewCard.js
│   │   └── TrendChart.js
│   ├── Properties/          # Property management
│   │   ├── PropertyForm.js
│   │   └── PropertyTable.js
│   ├── Tenants/             # Tenant management
│   │   ├── TenantForm.js
│   │   └── TenantTable.js
│   └── Rent/                # Payment management
│       ├── RentForm.js
│       └── RentTable.js
├── services/
│   └── api.js               # Centralized API client
├── context/
│   └── OwnerContext.js      # Global state management
├── App.js                   # Root component
├── index.js                 # Entry point
└── .env                     # Environment configuration
```

## API Documentation

### Base URL: `http://localhost:8080/api`

### Authentication Endpoints
- `POST /auth/login` - Login with email and password
- `POST /auth/register` - Register new owner account
- `GET /auth/me` - Get current user info (requires token)

### Property Endpoints
- `GET /properties` - List all properties
- `GET /properties/{id}` - Get property details
- `POST /properties` - Create new property
- `PUT /properties/{id}` - Update property
- `DELETE /properties/{id}` - Delete property

### Tenant Endpoints
- `GET /tenants` - List all tenants
- `GET /tenants/{id}` - Get tenant details
- `POST /tenants` - Create new tenant
- `PUT /tenants/{id}` - Update tenant
- `DELETE /tenants/{id}` - Delete tenant

### Payment Endpoints
- `GET /payments` - List all payments
- `GET /payments/{id}` - Get payment details
- `POST /payments` - Create new payment
- `PUT /payments/{id}` - Update payment
- `DELETE /payments/{id}` - Delete payment

## Configuration

### Environment Variables (Frontend)
```
REACT_APP_API_URL=http://localhost:8080
```

### Backend Properties
**Development (H2)**: `application-dev.properties`
```properties
spring.profiles.active=dev
spring.datasource.url=jdbc:h2:mem:testdb;MODE=PostgreSQL
spring.h2.console.enabled=true
```

**Production (PostgreSQL)**: `application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/rentdb
spring.datasource.username=postgres
spring.datasource.password=your_password
```

## Authentication Flow

1. User registers with email/password
2. Backend validates and creates Owner in database
3. JWT token generated and returned
4. Frontend stores token in localStorage
5. All requests include token in Authorization header
6. Backend validates token and extracts user ID

## Database Schema

### Owners Table
```sql
CREATE TABLE owners (
  id UUID PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) UNIQUE NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  company VARCHAR(255),
  phone VARCHAR(20)
);
```

### Properties Table
```sql
CREATE TABLE properties (
  id UUID PRIMARY KEY,
  owner_id UUID NOT NULL,
  name VARCHAR(255) NOT NULL,
  type VARCHAR(100) NOT NULL,
  address VARCHAR(500) NOT NULL,
  rent INTEGER NOT NULL,
  status VARCHAR(50) NOT NULL,
  FOREIGN KEY (owner_id) REFERENCES owners(id)
);
```

### Tenants Table
```sql
CREATE TABLE tenants (
  id UUID PRIMARY KEY,
  owner_id UUID NOT NULL,
  property_id UUID NOT NULL,
  name VARCHAR(255) NOT NULL,
  phone VARCHAR(20),
  email VARCHAR(255),
  id_proof VARCHAR(100),
  FOREIGN KEY (owner_id) REFERENCES owners(id),
  FOREIGN KEY (property_id) REFERENCES properties(id)
);
```

### Payments Table
```sql
CREATE TABLE payments (
  id UUID PRIMARY KEY,
  owner_id UUID NOT NULL,
  tenant_id UUID NOT NULL,
  property_id UUID NOT NULL,
  month VARCHAR(50) NOT NULL,
  amount INTEGER NOT NULL,
  status VARCHAR(50) NOT NULL,
  method VARCHAR(100),
  FOREIGN KEY (owner_id) REFERENCES owners(id),
  FOREIGN KEY (tenant_id) REFERENCES tenants(id),
  FOREIGN KEY (property_id) REFERENCES properties(id)
);
```

## How to Use

### 1. Register Account
- Go to http://localhost:3000
- Click "Register"
- Enter name, email, and password
- Click "Register"

### 2. Add Properties
- After login, click "Properties"
- Click "Add Property"
- Fill in property details (name, type, address, rent, status)
- Click "Save"

### 3. Add Tenants
- Go to "Tenants"
- Click "Add Tenant"
- Select property
- Enter tenant details (name, phone, email, ID proof)
- Click "Save"

### 4. Track Payments
- Go to "Rent"
- Click "Add Payment"
- Select tenant and property
- Enter payment details (month, amount, status, method)
- Click "Save"

### 5. View Dashboard
- Dashboard shows:
  - Total properties count
  - Total tenants count
  - Monthly revenue
  - Pending payments
  - Total revenue

## Troubleshooting

### Backend Issues
- **Port 8080 in use**: Change port in `application.properties` → `server.port=8081`
- **Build fails**: Run `mvn clean install -DskipTests` with verbose output
- **Database errors**: Check H2 console or PostgreSQL connection settings

### Frontend Issues
- **Port 3000 in use**: Set environment variable or modify `package.json` scripts
- **CORS errors**: Check `CorsConfig.java` has correct origin (localhost:3000)
- **API call failures**: Check browser Network tab, verify backend is running

### Database Issues
- **H2 empty on restart**: Normal behavior for in-memory database
- **Connection refused**: Check PostgreSQL is running if using it
- **Table creation failed**: Verify `ddl-auto=create-drop` setting

## Performance Optimization

- Implement pagination for large datasets
- Add caching for frequently accessed data
- Use database indexes on foreign keys
- Lazy load images and components
- Minify and compress frontend assets

## Security Considerations

- Change default JWT secret in production
- Use HTTPS in production
- Implement rate limiting
- Add input validation
- Use strong password requirements
- Enable CSRF protection if needed

## Future Enhancements

- Mobile app using React Native
- Advanced reporting and analytics
- Automated payment reminders
- Email notifications
- Document management
- Expense tracking
- Lease agreement management
- Maintenance request tracking

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is open source and available under the MIT License.

## Support

For issues, please refer to:
- Backend logs in Maven console
- Frontend logs in browser DevTools
- H2 console at http://localhost:8080/h2-console
- Check SETUP_AND_RUN_GUIDE.md for detailed setup instructions

## Author

Created as a full-stack property management solution.

---

**Happy coding! 🚀**
