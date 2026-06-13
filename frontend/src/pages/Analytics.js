import React, { useState, useEffect } from 'react';
import { getAnalytics } from '../services/api';

function Analytics() {
  const [analytics, setAnalytics] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchAnalytics();
  }, []);

  const fetchAnalytics = async () => {
    try {
      setLoading(true);
      const data = await getAnalytics();
      setAnalytics(data);
    } catch (error) {
      console.error('Error fetching analytics:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="text-center py-8">Loading analytics...</div>;
  }

  if (!analytics) {
    return <div className="text-center py-8">No analytics data available</div>;
  }

  return (
    <div className="space-y-6">
      <h1 className="text-3xl font-bold text-gray-800">Analytics Dashboard</h1>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
        <div className="card bg-blue-50 border-l-4 border-blue-600">
          <h3 className="text-gray-600 text-sm font-semibold mb-2">Total Vehicles Today</h3>
          <p className="text-4xl font-bold text-blue-600">{analytics.totalVehiclesToday || 0}</p>
        </div>

        <div className="card bg-green-50 border-l-4 border-green-600">
          <h3 className="text-gray-600 text-sm font-semibold mb-2">Total Revenue</h3>
          <p className="text-4xl font-bold text-green-600">₹{analytics.totalRevenue || 0}</p>
        </div>

        <div className="card bg-orange-50 border-l-4 border-orange-600">
          <h3 className="text-gray-600 text-sm font-semibold mb-2">Most Used Floor</h3>
          <p className="text-4xl font-bold text-orange-600">Floor {analytics.mostUsedFloor || '-'}</p>
        </div>

        <div className="card bg-purple-50 border-l-4 border-purple-600">
          <h3 className="text-gray-600 text-sm font-semibold mb-2">Most Used Vehicle</h3>
          <p className="text-2xl font-bold text-purple-600 capitalize">{analytics.mostUsedVehicleType || '-'}</p>
        </div>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div className="card">
          <h3 className="text-lg font-semibold mb-4 text-gray-700">Daily Revenue</h3>
          <p className="text-3xl font-bold text-green-600">₹{analytics.dailyRevenue || 0}</p>
        </div>

        <div className="card">
          <h3 className="text-lg font-semibold mb-4 text-gray-700">Weekly Revenue</h3>
          <p className="text-3xl font-bold text-blue-600">₹{analytics.weeklyRevenue || 0}</p>
        </div>

        <div className="card">
          <h3 className="text-lg font-semibold mb-4 text-gray-700">Monthly Revenue</h3>
          <p className="text-3xl font-bold text-purple-600">₹{analytics.monthlyRevenue || 0}</p>
        </div>
      </div>

      <div className="card">
        <h3 className="text-lg font-semibold mb-4 text-gray-700">Occupancy Percentage</h3>
        <div className="flex items-center space-x-4">
          <div className="flex-1 bg-gray-200 rounded-full h-8">
            <div
              className="bg-blue-600 h-8 rounded-full flex items-center justify-center text-white font-bold"
              style={{ width: `${analytics.occupancyPercentage || 0}%` }}
            >
              {analytics.occupancyPercentage || 0}%
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Analytics;
