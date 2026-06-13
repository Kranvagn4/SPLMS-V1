import React, { useState } from 'react';
import { vehicleExit } from '../services/api';

function VehicleExit() {
  const [ticketId, setTicketId] = useState('');
  const [exitData, setExitData] = useState(null);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      setLoading(true);
      setError(null);
      const response = await vehicleExit(ticketId);
      setExitData(response);
      setTicketId('');
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to process vehicle exit');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-2xl mx-auto">
      <h1 className="text-3xl font-bold mb-6 text-gray-800">Vehicle Exit</h1>

      <form onSubmit={handleSubmit} className="card space-y-6">
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-2">
            Parking Ticket ID *
          </label>
          <input
            type="text"
            value={ticketId}
            onChange={(e) => setTicketId(e.target.value)}
            placeholder="Enter ticket ID"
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
          {loading ? 'Processing...' : 'Process Exit'}
        </button>
      </form>

      {exitData && (
        <div className="mt-8 card bg-blue-50 border-2 border-blue-500">
          <h2 className="text-2xl font-bold text-blue-700 mb-4">✅ Exit Processed</h2>
          <div className="space-y-3">
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Vehicle Number:</span>
              <span className="text-lg">{exitData.vehicleNumber}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Entry Time:</span>
              <span className="text-lg">{new Date(exitData.entryTime).toLocaleString()}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Exit Time:</span>
              <span className="text-lg">{new Date(exitData.exitTime).toLocaleString()}</span>
            </div>
            <div className="flex justify-between py-2 border-b">
              <span className="font-medium">Duration:</span>
              <span className="text-lg">{exitData.duration}</span>
            </div>
            <div className="flex justify-between py-2 bg-yellow-100 p-3 rounded font-bold">
              <span>Total Fee:</span>
              <span className="text-xl text-orange-600">₹{exitData.fee}</span>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default VehicleExit;
