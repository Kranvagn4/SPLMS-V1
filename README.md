# Smart Parking Lot Management System

A modern, full-stack parking lot management solution built with React, Spring Boot, and MySQL.

## 🚗 Features

### Core Functionality
- **Vehicle Entry**: Automatic parking spot allocation based on vehicle type
- **Vehicle Exit**: Automatic fee calculation based on parking duration
- **Parking Dashboard**: Real-time availability for floors and vehicle types
- **Search Vehicle**: Find parked vehicles by vehicle number or ticket ID
- **Parking History**: View all parking transactions
- **Analytics Dashboard**: Real-time parking statistics and revenue tracking

### Pricing Rules
- **Car**: ₹50 (first hour) + ₹20 (per additional hour)
- **Bike**: ₹20 (first hour) + ₹10 (per additional hour)
- **Truck**: ₹100 (first hour) + ₹50 (per additional hour)

### Advanced Features
- **Admin Dashboard**: Manage floors, spots, and pricing (bonus)
- **Revenue Reports**: Daily, weekly, and monthly revenue analytics
- **Occupancy Metrics**: Real-time parking occupancy tracking

## 📋 Project Structure

```
ProjPrePla/
├── frontend/                    # React Frontend
│   ├── public/
│   ├── src/
│   │   ├── components/         # Reusable components
│   │   ├── pages/              # Page components
│   │   ├── services/           # API services
│   │   ├── styles/             # Tailwind CSS
│   │   ├── App.js              # Main app component
│   │   └── index.js            # Entry point
│   ├── package.json
│   ├── tailwind.config.js
│   └── .env
├── backend/                     # Spring Boot Backend
│   ├── src/main/java/com/parking/
│   │   ├── controller/         # REST Controllers
│   │   ├── service/            # Business logic
│   │   ├── repository/         # Data access layer
│   │   ├── entity/             # JPA Entities
│   │   ├── dto/                # Data Transfer Objects
│   │   └── exception/          # Custom exceptions
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   └── .gitignore
└── database/                    # Database Schema
    └── schema.sql
```

## 🛠️ Tech Stack

### Frontend
- **React** 18.2.0
- **Tailwind CSS** 3.3.0
- **Axios** for API calls
- **React Router** for navigation

### Backend
- **Java** 17
- **Spring Boot** 3.1.5
- **Spring Data JPA**
- **MySQL** 8.0
- **Lombok** for reducing boilerplate
- **Maven** for dependency management

### Database
- **MySQL** 8.0
- **InnoDB** engine for transactions

## 📦 Installation & Setup

### Prerequisites
- Node.js (v16+)
- Java 17+
- MySQL 8.0+
- Maven 3.8+

### Step 1: Database Setup
```bash
# Open MySQL command line and execute:
mysql -u root -p < database/schema.sql
```

### Step 2: Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
# Backend runs on http://localhost:8080
```

### Step 3: Frontend Setup
```bash
cd frontend
npm install
npm start
# Frontend runs on http://localhost:3000
```

## 🚀 API Endpoints

### Vehicle Management
- `POST /api/vehicles/entry` - Register vehicle entry
- `POST /api/vehicles/exit/{ticketId}` - Process vehicle exit
- `GET /api/vehicles/search/{vehicleNumber}` - Search vehicle
- `GET /api/vehicles/availability` - Get vehicle type availability

### Parking Management
- `GET /api/floors/availability` - Get floor-wise availability
- `GET /api/tickets/{ticketId}` - Get ticket details
- `GET /api/tickets/history` - Get parking history

### Analytics
- `GET /api/analytics` - Get parking analytics

## 📊 Database Schema

### Tables
- **floors**: Parking lot floors
- **vehicles**: Vehicle information
- **parking_spots**: Individual parking spots with availability status
- **parking_tickets**: Parking transactions

## 🧪 Testing

### Sample Test Data
The database schema includes pre-configured test data:
- 3 Floors with 40, 45, and 30 parking spots respectively
- 60 Car spots, 40 Bike spots, 15 Truck spots

### Testing Workflow
1. Open Frontend: http://localhost:3000
2. Vehicle Entry:
   - Enter a vehicle number (e.g., "HR-26-AB-1234")
   - Select vehicle type
   - Receive parking ticket with spot details
3. Vehicle Exit:
   - Enter the parking ticket ID
   - View calculated fee and duration
4. Dashboard:
   - Check real-time availability
   - View analytics metrics

## 📈 Evaluation Criteria

- Database Design: 15%
- Backend APIs: 25%
- Frontend UI: 20%
- Business Logic: 20%
- Code Quality: 10%
- Additional Features: 10%

## 📝 Key Implementation Highlights

✅ **Layered Architecture**: Controller → Service → Repository pattern
✅ **Exception Handling**: Global exception handler with custom exceptions
✅ **Input Validation**: Comprehensive validation at API level
✅ **Responsive UI**: Mobile-friendly design with Tailwind CSS
✅ **Real-time Data**: Dynamic availability updates
✅ **Smart Algorithms**: Nearest spot allocation for quick parking
✅ **Transaction Management**: Consistent database state
✅ **Security**: Input sanitization and error handling

## 🎯 Learning Outcomes

By completing this project, you'll learn:
- ✅ Object-Oriented Design principles
- ✅ Database modeling and optimization
- ✅ REST API development best practices
- ✅ Full-stack development workflow
- ✅ Spring Boot framework architecture
- ✅ React component design patterns
- ✅ Real-world system design
- ✅ Software engineering best practices

## 📄 License

This project is for educational purposes.

## 👨‍💻 Support

For issues, questions, or contributions, please refer to the project documentation.

---

**Happy Coding! 🎉**
