import React, { useState, useEffect } from 'react';
import { getFloorAvailability, getVehicleTypeAvailability } from '../services/api';

function Dashboard() {
  const [floorData, setFloorData] = useState([]);
  const [vehicleData, setVehicleData] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      setLoading(true);
      const floors = await getFloorAvailability();
      const vehicles = await getVehicleTypeAvailability();
      setFloorData(floors);
      setVehicleData(vehicles);
    } catch (error) {
      console.error('Error fetching dashboard data:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="text-center py-8">Loading...</div>;
  }

  return (
    <div className="space-y-8">
      <h1 className="text-4xl font-bold text-gray-800">Parking Dashboard</h1>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
        {/* Floor-wise Availability */}
        <div className="card">
          <h2 className="text-2xl font-semibold mb-4 text-gray-700">Floor-wise Availability</h2>
          <div className="space-y-3">
            {floorData.length > 0 ? (
              floorData.map((floor) => (
                <div key={floor.floorId} className="flex justify-between items-center p-3 bg-gray-50 rounded">
                  <span className="font-medium">Floor {floor.floorNumber}</span>
                  <span className="text-blue-600 font-bold">{floor.availableSpots} Available</span>
                </div>
              ))
            ) : (
              <p>No floor data available</p>
            )}
          </div>
        </div>

        {/* Vehicle-wise Availability */}
        <div className="card">
          <h2 className="text-2xl font-semibold mb-4 text-gray-700">Vehicle-wise Availability</h2>
          <div className="space-y-3">
            {vehicleData.length > 0 ? (
              vehicleData.map((vehicle) => (
                <div key={vehicle.vehicleType} className="flex justify-between items-center p-3 bg-gray-50 rounded">
                  <span className="font-medium capitalize">{vehicle.vehicleType} Spots</span>
                  <span className="text-green-600 font-bold">{vehicle.availableSpots} Available</span>
                </div>
              ))
            ) : (
              <p>No vehicle data available</p>
            )}
          </div>
        </div>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        <button 
          onClick={() => window.location.href = '/vehicle-entry'}
          className="btn-primary text-center py-4"
        >
          ➕ Vehicle Entry
        </button>
        <button 
          onClick={() => window.location.href = '/vehicle-exit'}
          className="btn-primary text-center py-4"
        >
          ➖ Vehicle Exit
        </button>
        <button 
          onClick={() => window.location.href = '/search-vehicle'}
          className="btn-primary text-center py-4"
        >
          🔍 Search Vehicle
        </button>
      </div>
    </div>
  );
}

export default Dashboard;
