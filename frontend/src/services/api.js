import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_BASE_URL || 'http://localhost:8080/api';

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Vehicle Entry
export const vehicleEntry = (data) => {
  return apiClient.post('/vehicles/entry', data).then(res => res.data);
};

// Vehicle Exit
export const vehicleExit = (ticketId) => {
  return apiClient.post(`/vehicles/exit/${ticketId}`).then(res => res.data);
};

// Search Vehicle
export const searchVehicle = (searchType, searchValue) => {
  if (searchType === 'vehicleNumber') {
    return apiClient.get(`/vehicles/search/${searchValue}`).then(res => res.data);
  } else {
    return apiClient.get(`/tickets/${searchValue}`).then(res => res.data);
  }
};

// Get Floor Availability
export const getFloorAvailability = () => {
  return apiClient.get('/floors/availability').then(res => res.data);
};

// Get Vehicle Type Availability
export const getVehicleTypeAvailability = () => {
  return apiClient.get('/vehicles/availability').then(res => res.data);
};

// Get Parking History
export const getParkingHistory = () => {
  return apiClient.get('/tickets/history').then(res => res.data);
};

// Get Analytics
export const getAnalytics = () => {
  return apiClient.get('/analytics').then(res => res.data);
};

export default apiClient;
