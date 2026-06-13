import React from 'react';
import { Link } from 'react-router-dom';

function Navbar() {
  return (
    <nav className="bg-blue-600 text-white shadow-lg">
      <div className="container mx-auto px-4 py-4">
        <div className="flex justify-between items-center">
          <Link to="/" className="text-2xl font-bold">
            🅿️ Smart Parking Lot
          </Link>
          <div className="flex space-x-6">
            <Link to="/" className="hover:text-blue-200 transition">Dashboard</Link>
            <Link to="/vehicle-entry" className="hover:text-blue-200 transition">Entry</Link>
            <Link to="/vehicle-exit" className="hover:text-blue-200 transition">Exit</Link>
            <Link to="/search-vehicle" className="hover:text-blue-200 transition">Search</Link>
            <Link to="/parking-history" className="hover:text-blue-200 transition">History</Link>
            <Link to="/analytics" className="hover:text-blue-200 transition">Analytics</Link>
          </div>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;
