import { data } from "react-router-dom";
import API from "./api";

// 🔐 Login API
export const loginUser = async (loginData) => {
  try {
    const response = await API.post("/auth/login", loginData);

    // Save token
    localStorage.setItem("token", response.data.token);

    return response.data;
  } catch (error) {
    throw error.response?.data || "Login failed";
  }
};

// 📝 Register API (ADD THIS)
export const registerUser = async (registerData) => {
  try {
    const response = await API.post("/register", data);
    return response.data;
  } catch (error) {
    throw error.response?.data || "Registration failed";
  }
};

// 🚪 Logout (Bonus)
export const logoutUser = () => {
  localStorage.removeItem("token");
};