import { useState } from "react";
import API from "../services/api";
import "./Auth.css";

function Login() {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const login = async () => {

    const res = await API.post("/login", {
      email,
      password
    });

    localStorage.setItem("token", res.data);
    alert("Login successful");
  };

  return (
    <div className="auth-container">

      <div className="auth-card">

        <h2>Login</h2>

        <input placeholder="Email" onChange={(e)=>setEmail(e.target.value)} />
        <input type="password" placeholder="Password" onChange={(e)=>setPassword(e.target.value)} />

        <button onClick={login}>Login</button>

      </div>

    </div>
  );
}

export default Login;