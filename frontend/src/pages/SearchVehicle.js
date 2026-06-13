import React, { useState } from 'react';
import { searchVehicle } from '../services/api';

function SearchVehicle() {
  const [searchType, setSearchType] = useState('vehicleNumber');
  const [searchValue, setSearchValue] = useState('');
  const [vehicleData, setVehicleData] = useState(null);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleSearch = async (e) => {
    e.preventDefault();
    try {
      setLoading(true);
      setError(null);
      const response = await searchVehicle(searchType, searchValue);
      setVehicleData(response);
    } catch (err) {
      setError(err.response?.data?.message || 'Vehicle not found');
      setVehicleData(null);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-2xl mx-auto">
      <h1 className="text-3xl font-bold mb-6 text-gray-800">Search Vehicle</h1>

      <form onSubmit={handleSearch} className="card space-y-6">
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Search By
          </label>
          <select
            value={searchType}
            onChange={(e) => setSearchType(e.target.value)}
            className="input-field"
          >
            <option value="vehicleNumber">Vehicle Number</option>
            <option value="ticketId">Ticket ID</option>
          </select>
        </div>

        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            {searchType === 'vehicleNumber' ? 'Vehicle Number' : 'Ticket ID'} *
          </label>
          <input
            type="text"
            value={searchValue}
            onChange={(e) => setSearchValue(e.target.value)}
            placeholder={searchType === 'vehicleNumber' ? 'e.g., HR-26-AB-1234' : 'e.g., TICKET-123'}
            className="input-field"
            required
          />
        </div>

        {error && (
          <div className="p-4 bg-red-100 border border-red-400 text-red-700 rounded">
            {error}
          </div>
        )}

        <button
          type="submit"
          disabled={loading}
          className="btn-primary w-full"
        >
          {loading ? 'Searching...' : 'Search'}
        </button>
      </form>

      {vehicleData && (
        <div className="mt-8 card bg-gray-50">
          <h2 className="text-2xl font-bold text-gray-800 mb-4">Vehicle Details</h2>
          <div className="space-y-3">
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Vehicle Number:</span>
              <span className="text-lg">{vehicleData.vehicleNumber}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Vehicle Type:</span>
              <span className="text-lg capitalize">{vehicleData.vehicleType}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Ticket ID:</span>
              <span className="text-lg">{vehicleData.ticketId}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Floor Number:</span>
              <span className="text-lg">{vehicleData.floorNumber}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Spot Number:</span>
              <span className="text-lg">{vehicleData.spotNumber}</span>
            </div>
            <div className="flex justify-between py-2">
              <span className="font-medium">Entry Time:</span>
              <span className="text-lg">{new Date(vehicleData.entryTime).toLocaleString()}</span>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default SearchVehicle;
