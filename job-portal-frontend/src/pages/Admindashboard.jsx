import { useEffect, useState } from "react";
import API from "../services/api";
import "./AdminDashboard.css";

function AdminDashboard() {

  const [users, setUsers] = useState([]);
  const [jobs, setJobs] = useState([]);

  useEffect(() => {

    API.get("/admin/users")
      .then(res => setUsers(res.data))
      .catch(() => setUsers([]));

    API.get("/admin/jobs")
      .then(res => setJobs(res.data))
      .catch(() => setJobs([]));

  }, []);

  return (

    <div className="admin-container">

      <div className="admin-header">
        <h2 className="admin-title">🚀 Admin Dashboard</h2>
        <p className="admin-subtitle">Manage Users and Jobs Easily</p>
      </div>

      <div className="admin-sections">

        {/* USERS */}
        <div className="admin-card">

          <h3>👥 Users <span className="count">{users.length}</span></h3>

          <div className="admin-list">
            {users.length === 0 ? (
              <p className="empty">No users found</p>
            ) : (
              users.map(user => (
                <p key={user.id} className="admin-item">
                  👤 {user.name}
                </p>
              ))
            )}
          </div>

        </div>

        {/* JOBS */}
        <div className="admin-card">

          <h3>💼 Jobs <span className="count">{jobs.length}</span></h3>

          <div className="admin-list">
            {jobs.length === 0 ? (
              <p className="empty">No jobs found</p>
            ) : (
              jobs.map(job => (
                <p key={job.id} className="admin-item">
                  💼 {job.title}
                </p>
              ))
            )}
          </div>

        </div>

      </div>

    </div>

  );

}

export default AdminDashboard;