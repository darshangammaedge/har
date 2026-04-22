import { useState } from "react";
import { registerUser } from "../services/AuthService";
import "./Auth.css";

function Register() {

  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleRegister = async () => {

    try {
      const response = await registerUser({
        name,
        email,
        password
      });

      alert("User Registered Successfully");
      console.log(response.data);

    } catch (error) {
      console.error(error);
      alert("Registration Failed");
    }
  };

  return (

    <div className="auth-container">

      <div className="auth-card">

        <h2>Register</h2>

        <input type="text" placeholder="Name" value={name} onChange={(e)=>setName(e.target.value)} />
        <input type="email" placeholder="Email" value={email} onChange={(e)=>setEmail(e.target.value)} />
        <input type="password" placeholder="Password" value={password} onChange={(e)=>setPassword(e.target.value)} />

        <button onClick={handleRegister}>Register</button>

      </div>

    </div>

  );

}

export default Register;