import { useEffect,useState } from "react";
import { getAllJobs } from "../services/jobService";
import JobCard from "../components/JobCard";
import "./Jobs.css";

function Jobs(){

  const[jobs,setJobs] = useState([]);

  useEffect(()=>{

    getAllJobs()
      .then(res=>{
        setJobs(res);  // ✅ FIXED
      })
      .catch(err=>{
        console.error(err);
      });

  },[]);

  return(

    <div className="jobs-container">

      <h2 className="jobs-title">💼 Available Jobs</h2>

      <div className="jobs-grid">
        {jobs.map(job => (
          <JobCard key={job.id} job={job}/>
        ))}
      </div>

    </div>

  );

}

export default Jobs;