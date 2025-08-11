import axios from "axios";

const API_BASE = "http://localhost:8080";

export const loginNormal = (email, password) =>
  axios.post(`${API_BASE}/auth/login`, { email, password });

export const loginGoogle = () =>
  window.location.href = `${API_BASE}/oauth2/authorization/google`;
