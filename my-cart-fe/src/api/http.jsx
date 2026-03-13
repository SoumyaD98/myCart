import axios from 'axios';

export const http = axios.create({
  baseURL: 'http://localhost:8080',
  timeout: 15000,
});

export function setBasicAuth(username, password) {
  const token = btoa(`${username}:${password}`);
  http.defaults.headers.common['Authorization'] = `Basic ${token}`;
}

export function clearAuth() {
  delete http.defaults.headers.common['Authorization'];
}