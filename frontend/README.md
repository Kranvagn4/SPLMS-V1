frontend/README.md

# Frontend - Smart Parking Lot Management System

React-based responsive UI for parking lot management.

## 🛠️ Technology Stack
- **React** 18.2.0
- **Tailwind CSS** 3.3.0
- **Axios** for HTTP requests
- **React Router** for navigation
- **JavaScript (ES6+)**

## 📁 Project Structure
```
src/
├── components/             # Reusable UI components
│   └── Navbar.js
├── pages/                  # Page components
│   ├── Dashboard.js        # Main dashboard
│   ├── VehicleEntry.js     # Vehicle entry form
│   ├── VehicleExit.js      # Vehicle exit form
│   ├── SearchVehicle.js    # Vehicle search
│   ├── ParkingHistory.js   # History view
│   └── Analytics.js        # Analytics dashboard
├── services/               # API service
│   └── api.js              # Axios instance & API calls
├── styles/                 # CSS styles
│   └── index.css           # Global styles
├── App.js                  # Main app component
└── index.js                # React DOM render

public/
└── index.html              # HTML template

.env                        # Environment variables
package.json                # Dependencies
tailwind.config.js          # Tailwind configuration
postcss.config.js           # PostCSS configuration
```

## 🚀 Installation & Running

### Prerequisites
- Node.js 16+ and npm

### Steps
```bash
# 1. Navigate to frontend directory
cd frontend

# 2. Install dependencies
npm install

# 3. Create .env file (if needed)
cp .env.example .env

# 4. Configure API base URL
# Edit: .env
# REACT_APP_API_BASE_URL=http://localhost:8080/api

# 5. Start development server
npm start

# Runs on http://localhost:3000
```

## 🎨 Pages Overview

### Dashboard (/)
- Real-time floor availability
- Vehicle type availability
- Quick action buttons
- Dynamic data refresh

### Vehicle Entry (/vehicle-entry)
- Vehicle number input
- Vehicle type selector
- Automatic spot allocation
- Parking ticket display

### Vehicle Exit (/vehicle-exit)
- Ticket ID input
- Automatic fee calculation
- Exit details display
- Transaction confirmation

### Search Vehicle (/search-vehicle)
- Search by vehicle number or ticket ID
- Vehicle location details
- Entry time display

### Parking History (/parking-history)
- Table view of all transactions
- Vehicle information
- Entry/exit times
- Calculated fees

### Analytics (/analytics)
- Total vehicles parked today
- Revenue metrics (daily, weekly, monthly)
- Most used floor
- Most used vehicle type
- Occupancy percentage gauge

## 📡 API Integration

### Base URL
```javascript
REACT_APP_API_BASE_URL=http://localhost:8080/api
```

### API Service File
`src/services/api.js` contains all API calls:
```javascript
// Vehicle management
vehicleEntry(data)
vehicleExit(ticketId)
searchVehicle(searchType, searchValue)

// Availability
getFloorAvailability()
getVehicleTypeAvailability()

// History & Analytics
getParkingHistory()
getAnalytics()
```

## 🎨 Styling
- **Tailwind CSS**: Utility-first CSS framework
- **Responsive Design**: Mobile-first approach
- **Custom Classes**: Located in `src/styles/index.css`
  - `.card`: Card component styling
  - `.btn-primary`: Primary button
  - `.btn-secondary`: Secondary button
  - `.input-field`: Input field styling

## 📦 Key Dependencies
- **react**: UI library
- **react-dom**: React DOM rendering
- **react-router-dom**: Client-side routing
- **axios**: HTTP client
- **tailwindcss**: CSS utility framework

## 🔧 Configuration
Edit `.env`:
```
REACT_APP_API_BASE_URL=http://localhost:8080/api
```

## 🚀 Build for Production
```bash
# Create production build
npm run build

# Build output in: build/
```

## 🧪 Testing
```bash
# Run tests
npm test

# Interactive mode
npm test -- --watch
```

## 🐛 Debugging
```bash
# Start with detailed logging
REACT_APP_DEBUG=true npm start

# Open browser dev tools (F12) to see:
# - Network requests
# - Console logs
# - Component state
```

## ♿ Accessibility Features
- Semantic HTML elements
- Proper ARIA labels
- Keyboard navigation support
- Color contrast compliance
- Responsive font sizes

## 📱 Responsive Breakpoints
- Mobile: < 640px
- Tablet: 640px - 1024px
- Desktop: > 1024px

## 🎯 Performance Optimizations
- Component code splitting
- Image lazy loading
- API request debouncing
- CSS minification (production)
- React.memo for components

## 💡 Best Practices Followed
✅ Functional components with hooks
✅ Custom hooks for reusable logic
✅ Proper error handling
✅ Loading states for async operations
✅ RESTful API consumption
✅ Environmental variable management
✅ Responsive design principles

---

See main README.md for full project documentation.
