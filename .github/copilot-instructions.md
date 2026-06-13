# Smart Parking Lot Management System - Copilot Instructions

This file contains workspace-specific instructions for GitHub Copilot to understand the project structure and provide better assistance.

## 📋 Project Overview

**Smart Parking Lot Management System** is a full-stack application for managing parking operations:
- **Frontend**: React 18.2 with Tailwind CSS
- **Backend**: Spring Boot 3.1.5 with Java 17
- **Database**: MySQL 8.0

## 🏗️ Architecture

### Frontend (`/frontend`)
- React functional components with hooks
- Tailwind CSS for styling
- Axios for API communication
- React Router for navigation
- Pages: Dashboard, VehicleEntry, VehicleExit, SearchVehicle, ParkingHistory, Analytics

### Backend (`/backend`)
- Layered architecture: Controller → Service → Repository
- Spring Boot REST APIs
- JPA entities with proper relationships
- Custom exception handling
- Price calculation service
- Analytics service

### Database (`/database`)
- MySQL database schema
- 4 main tables: floors, vehicles, parking_spots, parking_tickets
- 130 pre-configured parking spots across 3 floors
- Proper indexes and foreign keys

## 🔑 Key Files & Purposes

### Frontend Key Files
| File | Purpose |
|------|---------|
| `src/App.js` | Main React component with routing |
| `src/services/api.js` | Axios API client instance |
| `src/pages/*.js` | Page components |
| `src/components/Navbar.js` | Navigation component |
| `tailwind.config.js` | Tailwind configuration |

### Backend Key Files
| File | Purpose |
|------|---------|
| `pom.xml` | Maven dependencies and build config |
| `src/main/java/com/parking/ParkingLotManagementApplication.java` | Spring Boot entry point |
| `src/main/resources/application.properties` | Application configuration |
| `entity/*.java` | JPA entity classes |
| `service/*.java` | Business logic services |
| `controller/*.java` | REST API endpoints |
| `repository/*.java` | Data access layer |
| `exception/*.java` | Exception handling |

### Database Files
| File | Purpose |
|------|---------|
| `schema.sql` | Complete database schema with sample data |
| `README.md` | Database documentation and queries |

## 💰 Pricing Configuration

Currently hardcoded in `backend/src/main/java/com/parking/service/PriceCalculationService.java`:

```
CAR:    ₹50 first hour + ₹20 per additional hour
BIKE:   ₹20 first hour + ₹10 per additional hour
TRUCK:  ₹100 first hour + ₹50 per additional hour
```

## 🔌 API Base URL

- **Development**: `http://localhost:8080/api`
- **Environment Variable**: `REACT_APP_API_BASE_URL` in `.env`

## 📡 Main API Endpoints

```
POST   /api/vehicles/entry              - Register vehicle entry
POST   /api/vehicles/exit/{ticketId}    - Process vehicle exit
GET    /api/vehicles/search/{number}    - Search vehicle
GET    /api/vehicles/availability       - Get vehicle type availability
GET    /api/floors/availability         - Get floor availability
GET    /api/tickets/{ticketId}          - Get ticket details
GET    /api/tickets/history             - Get parking history
GET    /api/analytics                   - Get analytics data
```

## 🎯 Common Development Tasks

### Add a New Feature to Frontend
1. Create component in `src/pages/` or `src/components/`
2. Add route in `src/App.js`
3. Add API call in `src/services/api.js`
4. Style using Tailwind CSS classes

### Add a New API Endpoint to Backend
1. Create entity in `src/main/java/com/parking/entity/`
2. Create repository in `src/main/java/com/parking/repository/`
3. Add service logic in `src/main/java/com/parking/service/`
4. Create controller in `src/main/java/com/parking/controller/`
5. Create DTOs in `src/main/java/com/parking/dto/`

### Modify Database Schema
1. Update schema in `database/schema.sql`
2. Update corresponding entity class
3. Update repository queries if needed
4. Run `mvn clean install` to apply changes

## 🔄 Development Workflow

1. **Backend**: `cd backend && mvn spring-boot:run` (Port 8080)
2. **Frontend**: `cd frontend && npm start` (Port 3000)
3. **Database**: MySQL running on localhost:3306

## 📦 Dependencies to Know

### Frontend
- React Router: Client-side routing
- Axios: HTTP requests
- Tailwind CSS: Utility-first styling
- PostCSS: CSS processing

### Backend
- Spring Web: REST API support
- Spring Data JPA: ORM and repository pattern
- Lombok: Reduce boilerplate code
- MySQL Connector: Database driver

## 🚀 Getting Started

1. Read `/README.md` for full project documentation
2. Read `.github/SETUP.md` for quick start guide
3. Read `backend/README.md` for backend details
4. Read `frontend/README.md` for frontend details
5. Read `database/README.md` for database details

## 💡 Code Standards

### Java
- Use Lombok annotations (`@Data`, `@NoArgsConstructor`, etc.)
- Layered architecture: Controllers → Services → Repositories
- Exception handling with custom exceptions
- Service methods should be transactional (`@Transactional`)

### React
- Functional components with hooks
- Use Tailwind CSS utility classes
- Proper error handling and loading states
- Axios for API calls via `src/services/api.js`

### SQL
- Use proper indexing for performance
- Foreign keys for data integrity
- Parameterized queries (prevent SQL injection)

## ❓ Common Questions

**Q: How to add a new parking spot type?**
A: 
1. Update `Vehicle.VehicleType` enum in entity
2. Update `ParkingSpot.ParkingSpotType` enum in entity
3. Update database schema and existing spots
4. Update price calculation if needed

**Q: How to change parking fees?**
A: Edit `PriceCalculationService.java` constants

**Q: How to add authentication?**
A: Implement Spring Security with JWT tokens

**Q: How to deploy?**
A: See `/README.md` deployment section (when added)

## 🎓 Learning Resources

- **Spring Boot**: https://spring.io/projects/spring-boot
- **React**: https://react.dev
- **Tailwind CSS**: https://tailwindcss.com
- **MySQL**: https://dev.mysql.com

## ✅ Pre-implementation Checklist

Before coding a new feature:
- [ ] Understand current architecture
- [ ] Check if entity/table exists
- [ ] Verify API endpoint availability
- [ ] Check error handling approach
- [ ] Review similar implementations
- [ ] Plan database changes if needed

---

**Last Updated**: 2026-06-13
**Project Status**: ✅ Scaffolding Complete
