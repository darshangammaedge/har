import { useState } from "react";
import { addJob } from "../services/jobService";
import "./AddJob.css";

function AddJob() {

  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [location, setLocation] = useState("");
  const [salary, setSalary] = useState("");
  const [company, setCompany] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();

    const jobData = {
      title,
      description,
      location,
      salary,
      company
    };

    try {
      await addJob(jobData);
      alert("Job added successfully");
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <div className="form-container">

      <h2>Add Job</h2>

      <form onSubmit={handleSubmit} className="form-card">

        <input type="text" placeholder="Job Title" value={title} onChange={(e)=>setTitle(e.target.value)} />
        <input type="text" placeholder="Company" value={company} onChange={(e)=>setCompany(e.target.value)} />
        <input type="text" placeholder="Location" value={location} onChange={(e)=>setLocation(e.target.value)} />
        <input type="text" placeholder="Salary" value={salary} onChange={(e)=>setSalary(e.target.value)} />

        <textarea placeholder="Description" value={description} onChange={(e)=>setDescription(e.target.value)} />

        <button type="submit">Add Job</button>

      </form>

    </div>
  );
}

export default AddJob;