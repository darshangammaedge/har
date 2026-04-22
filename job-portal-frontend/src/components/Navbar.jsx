import { Link, useNavigate, useLocation } from "react-router-dom";
import "./Navbar.css";

function Navbar() {

  const navigate = useNavigate();
  const location = useLocation();

  const token = localStorage.getItem("token");

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/login");
  };

  return (

    <nav className="navbar">

      <div className="logo">
        JobPortal
      </div>

      <ul className="nav-links">

        <li>
          <Link 
            to="/" 
            className={location.pathname === "/" ? "active" : ""}
          >
            Home
          </Link>
        </li>

        <li>
          <Link 
            to="/jobs" 
            className={location.pathname === "/jobs" ? "active" : ""}
          >
            Jobs
          </Link>
        </li>

        <li>
          <Link 
            to="/admin" 
            className={location.pathname === "/admin" ? "active" : ""}
          >
            Admin
          </Link>
        </li>

      </ul>

      <div className="auth-buttons">

        {!token ? (
          <>
            <Link to="/login">
              <button className="login-btn">
                Login
              </button>
            </Link>

            <Link to="/register">
              <button className="register-btn">
                Register
              </button>
            </Link>
          </>
        ) : (
          <button className="register-btn" onClick={handleLogout}>
            Logout
          </button>
        )}

      </div>

    </nav>

  );

}

export default Navbar;