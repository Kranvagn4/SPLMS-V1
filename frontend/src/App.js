import React, { useState } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Dashboard from './pages/Dashboard';
import VehicleEntry from './pages/VehicleEntry';
import VehicleExit from './pages/VehicleExit';
import SearchVehicle from './pages/SearchVehicle';
import ParkingHistory from './pages/ParkingHistory';
import Analytics from './pages/Analytics';

function App() {
  return (
    <Router>
      <div className="min-h-screen bg-gray-50">
        <Navbar />
        <main className="container mx-auto py-6 px-4">
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/vehicle-entry" element={<VehicleEntry />} />
            <Route path="/vehicle-exit" element={<VehicleExit />} />
            <Route path="/search-vehicle" element={<SearchVehicle />} />
            <Route path="/parking-history" element={<ParkingHistory />} />
            <Route path="/analytics" element={<Analytics />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
