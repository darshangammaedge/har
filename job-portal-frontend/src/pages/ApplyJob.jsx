import { useEffect,useState } from "react";
import { getAllJobs } from "../services/jobService";
import JobCard from "../components/JobCard";

function Jobs(){

  const[jobs,setJobs] = useState([]);

  useEffect(()=>{

    getAllJobs().then(res=>{

      setJobs(res.data);

    });

  },[]);

  return(

    <div>

      <h2>Available Jobs</h2>

      {jobs.map(job => (

        <JobCard key={job.id} job={job}/>

      ))}

    </div>

  );

}

export default Jobs;