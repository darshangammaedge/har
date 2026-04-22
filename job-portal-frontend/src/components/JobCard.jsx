import { Link } from "react-router-dom";
import "./JobCard.css";

function JobCard({ job }) {
  return (
    <div className="job-card">

      <div className="job-header">
        <h2 className="job-title">{job.title}</h2>
        <span className="company">{job.company}</span>
      </div>

      <div className="job-tags">
        <span className="tag">📍 {job.location}</span>
        <span className="tag salary">💰 ₹{job.salary}</span>
      </div>

      <p className="description">
        {job.description.length > 100
          ? job.description.substring(0, 100) + "..."
          : job.description}
      </p>

      <Link to={`/apply/${job.id}`}>
        <button className="apply-btn">Apply Now</button>
      </Link>

    </div>
  );
}

export default JobCard;