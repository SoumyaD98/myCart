import axios from 'axios';

export const http = axios.create({
  baseURL: 'http://localhost:8765', 
  timeout: 15000,
});


http.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");

  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }

  return config;
});

// export function setBasicAuth(username, password) {
//   const token = btoa(`${username}:${password}`);
//   http.defaults.headers.common['Authorization'] = `Basic ${token}`;
// }

// export function clearAuth() {
//   delete http.defaults.headers.common['Authorization'];
// }