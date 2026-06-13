import React, { useState } from 'react';
import { vehicleEntry } from '../services/api';

function VehicleEntry() {
  const [formData, setFormData] = useState({
    vehicleNumber: '',
    vehicleType: 'car',
  });
  const [ticket, setTicket] = useState(null);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      setLoading(true);
      setError(null);
      const response = await vehicleEntry(formData);
      setTicket(response);
      setFormData({ vehicleNumber: '', vehicleType: 'car' });
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to register vehicle entry');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-2xl mx-auto">
      <h1 className="text-3xl font-bold mb-6 text-gray-800">Vehicle Entry</h1>

      <form onSubmit={handleSubmit} className="card space-y-6">
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Vehicle Number *
          </label>
          <input
            type="text"
            name="vehicleNumber"
            value={formData.vehicleNumber}
            onChange={handleChange}
            placeholder="e.g., HR-26-AB-1234"
            className="input-field"
            required
          />
        </div>

        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Vehicle Type *
          </label>
          <select
            name="vehicleType"
            value={formData.vehicleType}
            onChange={handleChange}
            className="input-field"
          >
            <option value="car">Car</option>
            <option value="bike">Bike</option>
            <option value="truck">Truck</option>
          </select>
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
          {loading ? 'Processing...' : 'Register Entry'}
        </button>
      </form>

      {ticket && (
        <div className="mt-8 card bg-green-50 border-2 border-green-500">
          <h2 className="text-2xl font-bold text-green-700 mb-4">✅ Entry Successful!</h2>
          <div className="space-y-3">
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Ticket ID:</span>
              <span className="text-lg font-bold text-blue-600">{ticket.ticketId}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Floor Number:</span>
              <span className="text-lg">{ticket.floorNumber}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Spot Number:</span>
              <span className="text-lg">{ticket.spotNumber}</span>
            </div>
            <div className="flex justify-between py-2">
              <span className="font-medium">Entry Time:</span>
              <span className="text-lg">{new Date(ticket.entryTime).toLocaleString()}</span>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default VehicleEntry;
