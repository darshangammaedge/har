import { Link } from "react-router-dom";
import "./Home.css";

function Home(){

  return(

    <div className="home-container">

      <div className="home-card">

        <h1>🚀 Find Your Dream Job</h1>

        <p>
          Explore thousands of opportunities and take the next step in your career
        </p>

        <div className="home-buttons">

          <Link to="/jobs">
            <button className="browse-btn">Browse Jobs</button>
          </Link>

          <Link to="/register">
            <button className="start-btn">Get Started</button>
          </Link>

        </div>

      </div>

    </div>

  );

}

export default Home;