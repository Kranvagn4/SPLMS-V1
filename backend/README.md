backend/README.md

# Backend - Smart Parking Lot Management System

Java Spring Boot REST API for parking lot management.

## 🛠️ Technology Stack
- **Java** 17
- **Spring Boot** 3.1.5
- **MySQL** 8.0
- **Maven** 3.8+
- **Lombok** for reducing boilerplate

## 📁 Project Structure
```
src/main/java/com/parking/
├── controller/             # REST API endpoints
│   ├── VehicleController
│   ├── FloorController
│   ├── ParkingTicketController
│   └── AnalyticsController
├── service/                # Business logic
│   ├── ParkingService
│   ├── PriceCalculationService
│   └── AnalyticsService
├── repository/             # Data access
│   ├── VehicleRepository
│   ├── FloorRepository
│   ├── ParkingSpotRepository
│   └── ParkingTicketRepository
├── entity/                 # JPA entities
│   ├── Vehicle
│   ├── Floor
│   ├── ParkingSpot
│   └── ParkingTicket
├── dto/                    # Data transfer objects
│   ├── VehicleEntryDTO
│   ├── VehicleExitDTO
│   └── ...
├── exception/              # Custom exceptions
│   ├── ParkingException
│   ├── ResourceNotFoundException
│   ├── NoSpotAvailableException
│   └── GlobalExceptionHandler
└── ParkingLotManagementApplication.java

src/main/resources/
└── application.properties

src/test/                  # Unit tests

pom.xml                    # Maven configuration
```

## 🚀 Installation & Running

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### Steps
```bash
# 1. Navigate to backend directory
cd backend

# 2. Install dependencies
mvn clean install

# 3. Configure database connection
# Edit: src/main/resources/application.properties
# Set: spring.datasource.url, username, password

# 4. Run application
mvn spring-boot:run

# Server starts on http://localhost:8080
```

## 📡 API Endpoints

### Vehicle Endpoints
- `POST /api/vehicles/entry` - Register vehicle entry
- `POST /api/vehicles/exit/{ticketId}` - Process vehicle exit
- `GET /api/vehicles/search/{vehicleNumber}` - Search vehicle by number
- `GET /api/vehicles/availability` - Get available spots by vehicle type

### Floor Endpoints
- `GET /api/floors/availability` - Get floor availability

### Ticket Endpoints
- `GET /api/tickets/{ticketId}` - Get ticket details
- `GET /api/tickets/history` - Get parking history

### Analytics Endpoints
- `GET /api/analytics` - Get parking analytics

## 💰 Pricing Rules
```
Car:   ₹50 (1st hour) + ₹20 (additional hours)
Bike:  ₹20 (1st hour) + ₹10 (additional hours)
Truck: ₹100 (1st hour) + ₹50 (additional hours)
```

## 🔧 Configuration
Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parking_lot_db
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

## 🧪 Testing
```bash
# Run tests
mvn test

# Run and skip tests
mvn clean install -DskipTests

# Run specific test class
mvn test -Dtest=VehicleServiceTest
```

## 📦 Key Dependencies
- **spring-boot-starter-web**: REST API support
- **spring-boot-starter-data-jpa**: ORM and database
- **mysql-connector-java**: MySQL driver
- **lombok**: Reduce boilerplate code
- **spring-boot-starter-validation**: Input validation

## 🎯 Implementation Highlights
✅ Layered architecture (Controller → Service → Repository)
✅ Exception handling with GlobalExceptionHandler
✅ Input validation at API level
✅ Transaction management with @Transactional
✅ Query optimization with custom queries
✅ REST best practices
✅ CORS enabled for frontend integration

## 🐛 Debugging
```bash
# Enable debug logging
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"

# View logs
tail -f target/spring-boot-app.log
```

---

See main README.md for full project documentation.
