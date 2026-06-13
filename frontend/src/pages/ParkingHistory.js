import React, { useState, useEffect } from 'react';
import { getParkingHistory } from '../services/api';

function ParkingHistory() {
  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchHistory();
  }, []);

  const fetchHistory = async () => {
    try {
      setLoading(true);
      const data = await getParkingHistory();
      setHistory(data);
    } catch (error) {
      console.error('Error fetching parking history:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="text-center py-8">Loading history...</div>;
  }

  return (
    <div>
      <h1 className="text-3xl font-bold mb-6 text-gray-800">Parking History</h1>

      <div className="card overflow-x-auto">
        <table className="w-full">
          <thead className="bg-gray-100 border-b">
            <tr>
              <th className="text-left p-3">Vehicle No.</th>
              <th className="text-left p-3">Type</th>
              <th className="text-left p-3">Entry Time</th>
              <th className="text-left p-3">Exit Time</th>
              <th className="text-right p-3">Fee (₹)</th>
            </tr>
          </thead>
          <tbody>
            {history.length > 0 ? (
              history.map((record) => (
                <tr key={record.ticketId} className="border-b hover:bg-gray-50">
                  <td className="p-3 font-medium">{record.vehicleNumber}</td>
                  <td className="p-3 capitalize">{record.vehicleType}</td>
                  <td className="p-3 text-sm">{new Date(record.entryTime).toLocaleString()}</td>
                  <td className="p-3 text-sm">
                    {record.exitTime ? new Date(record.exitTime).toLocaleString() : 'N/A'}
                  </td>
                  <td className="p-3 text-right font-bold">{record.fee || 'N/A'}</td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="5" className="p-4 text-center text-gray-500">
                  No parking history found
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default ParkingHistory;
