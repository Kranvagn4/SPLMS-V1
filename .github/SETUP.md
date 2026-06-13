# Smart Parking Lot Management - Quick Start Guide

## 🎯 Project Overview
A complete full-stack smart parking lot management system with real-time availability tracking, automatic fee calculation, and comprehensive analytics.

## 📋 What's Included

### ✅ Complete Backend (Spring Boot)
- REST APIs for all core functionality
- Layered architecture (Controller → Service → Repository)
- JPA entities with proper relationships
- Exception handling and validation
- Price calculation engine
- Analytics service

### ✅ Complete Frontend (React)
- Responsive dashboard with real-time data
- Vehicle entry/exit forms
- Search functionality
- Parking history view
- Analytics dashboard
- Navigation and routing

### ✅ Database Schema
- Pre-configured MySQL tables
- Sample data (3 floors with 130+ parking spots)
- Indexes for optimal performance
- Proper foreign key relationships

## 🚀 Quick Start

### Prerequisites
```bash
# Check Java version
java -version  # Should be 17+

# Check Node.js version
node --version  # Should be 16+

# Check MySQL
mysql --version  # Should be 8.0+
```

### 1. Database Setup
```bash
# Open MySQL client
mysql -u root -p

# Execute schema
source database/schema.sql

# Verify tables
USE parking_lot_db;
SHOW TABLES;
```

### 2. Start Backend
```bash
cd backend

# Install Maven dependencies
mvn clean install

# Run Spring Boot application
mvn spring-boot:run

# Backend will run on: http://localhost:8080
```

### 3. Start Frontend
```bash
cd frontend

# Install Node dependencies
npm install

# Start React development server
npm start

# Frontend will open at: http://localhost:3000
```

## 📖 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Main Endpoints

#### Vehicle Entry
```
POST /vehicles/entry
Body: {
  "vehicleNumber": "HR-26-AB-1234",
  "vehicleType": "car"
}
Response: {
  "ticketId": 1,
  "floorNumber": 1,
  "spotNumber": 5,
  "entryTime": "2024-06-13T10:30:00"
}
```

#### Vehicle Exit
```
POST /vehicles/exit/{ticketId}
Response: {
  "vehicleNumber": "HR-26-AB-1234",
  "entryTime": "2024-06-13T10:30:00",
  "exitTime": "2024-06-13T12:45:00",
  "duration": "135 minutes",
  "fee": 90.0
}
```

#### Floor Availability
```
GET /floors/availability
Response: [
  {
    "floorId": 1,
    "floorNumber": 1,
    "availableSpots": 38
  },
  ...
]
```

#### Vehicle Type Availability
```
GET /vehicles/availability
Response: [
  {
    "vehicleType": "car",
    "availableSpots": 50
  },
  ...
]
```

#### Parking History
```
GET /tickets/history
Response: [Array of completed parking transactions]
```

#### Analytics
```
GET /analytics
Response: {
  "totalVehiclesToday": 25,
  "totalRevenue": 5000,
  "dailyRevenue": 1200,
  "mostUsedFloor": 1,
  "mostUsedVehicleType": "car",
  "occupancyPercentage": 45
}
```

## 🎨 Frontend Pages

| Page | Path | Features |
|------|------|----------|
| Dashboard | / | Floor & vehicle availability overview |
| Vehicle Entry | /vehicle-entry | Register new parking entry |
| Vehicle Exit | /vehicle-exit | Process exit and show fee |
| Search | /search-vehicle | Find parked vehicles |
| History | /parking-history | View all transactions |
| Analytics | /analytics | Statistics and revenue |

## 📊 Database Structure

### Vehicles Table
```
- vehicle_id (PK)
- vehicle_number (UNIQUE)
- vehicle_type (ENUM: CAR, BIKE, TRUCK)
```

### Floors Table
```
- floor_id (PK)
- floor_number
```

### Parking Spots Table
```
- spot_id (PK)
- floor_id (FK)
- spot_number
- spot_type (ENUM: CAR, BIKE, TRUCK)
- is_available (BOOLEAN)
```

### Parking Tickets Table
```
- ticket_id (PK)
- vehicle_id (FK)
- spot_id (FK)
- entry_time
- exit_time (nullable)
- fee (nullable)
- is_active (BOOLEAN)
```

## 💰 Pricing Configuration

Edit in `backend/src/main/java/com/parking/service/PriceCalculationService.java`

```java
CAR:    ₹50 first hour + ₹20 per hour
BIKE:   ₹20 first hour + ₹10 per hour
TRUCK:  ₹100 first hour + ₹50 per hour
```

## 🔧 Configuration

### Backend Database Config
File: `backend/src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parking_lot_db
spring.datasource.username=root
spring.datasource.password=root
```

### Frontend API URL
File: `frontend/.env`
```
REACT_APP_API_BASE_URL=http://localhost:8080/api
```

## 📂 File Structure Summary

```
ProjPrePla/
├── README.md                          ← This file
├── database/
│   └── schema.sql                     ← Database setup
├── backend/                           ← Spring Boot application
│   ├── pom.xml
│   ├── src/main/java/com/parking/
│   │   ├── entity/                    ← JPA entities
│   │   ├── controller/                ← REST endpoints
│   │   ├── service/                   ← Business logic
│   │   ├── repository/                ← Data access
│   │   ├── dto/                       ← Data transfer objects
│   │   └── exception/                 ← Exception handling
│   └── src/main/resources/
│       └── application.properties
└── frontend/                          ← React application
    ├── package.json
    ├── tailwind.config.js
    ├── public/
    │   └── index.html
    └── src/
        ├── components/                ← Reusable UI components
        ├── pages/                     ← Page components
        ├── services/                  ← API client
        ├── styles/                    ← CSS files
        ├── App.js
        └── index.js
```

## 🧪 Testing Workflow

1. **Start both servers** (Backend and Frontend)

2. **Test Vehicle Entry**:
   - Go to `/vehicle-entry`
   - Enter: `HR-26-AB-1234` (or any number)
   - Select: `car`
   - Click "Register Entry"
   - Save the Ticket ID

3. **Test Vehicle Exit**:
   - Go to `/vehicle-exit`
   - Paste the Ticket ID
   - Click "Process Exit"
   - View the calculated fee

4. **Check Dashboard**:
   - Go to `/`
   - Verify availability updated

5. **View History**:
   - Go to `/parking-history`
   - See the completed transaction

6. **View Analytics**:
   - Go to `/analytics`
   - Check revenue and statistics

## ⚠️ Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| "Connection refused" | Check MySQL is running |
| "Database not found" | Run schema.sql script |
| CORS errors | Ensure Backend is running on port 8080 |
| Port already in use | Change port in `application.properties` |
| npm start fails | Delete `node_modules` and run `npm install` again |

## 🎓 Learning Path

1. **Understand the Architecture**: Review the layered structure
2. **Database Design**: Study the schema and relationships
3. **API Development**: Explore controller and service classes
4. **Frontend Components**: Examine React components and hooks
5. **Integration**: See how frontend calls backend APIs
6. **Testing**: Test all features using the dashboard

## 🎯 Next Steps to Enhance

- [ ] Add admin authentication/login
- [ ] Implement user roles (Admin, Customer, Manager)
- [ ] Add parking spot management UI
- [ ] Implement pricing rule configuration UI
- [ ] Add email notifications
- [ ] Create monthly/yearly reports
- [ ] Add export to PDF functionality
- [ ] Implement caching for performance
- [ ] Add unit and integration tests
- [ ] Deploy to cloud (AWS, Azure, etc.)

## 📞 Support & Debugging

### Check Backend is Running
```bash
curl http://localhost:8080/api/floors/availability
```

### Check Frontend is Running
```bash
curl http://localhost:3000
```

### View MySQL Logs
```bash
mysql -u root -p -e "SHOW PROCESSLIST;"
```

---

**You're all set! Start building and learning! 🚀**
