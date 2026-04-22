import API from "./api";

/* ===========================
   GET ALL JOBS
=========================== */
export const getAllJobs = async () => {
  try {
    const response = await API.get("/jobs");
    return response.data;
  } catch (error) {
    console.error("Error fetching jobs:", error);
    throw error;
  }
};

/* ===========================
   GET JOB BY ID
=========================== */
export const getJobById = async (id) => {
  try {
    const response = await API.get(`/jobs/${id}`);
    return response.data;
  } catch (error) {
    console.error("Error fetching job:", error);
    throw error;
  }
};

/* ===========================
   ADD JOB
=========================== */
export const addJob = async (jobData) => {
  try {
    const token = localStorage.getItem("token");

    const response = await API.post("/jobs/add", jobData, {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });

    return response.data;
  } catch (error) {
    console.error("Error adding job:", error);
    throw error;
  }
};

/* ===========================
   DELETE JOB
=========================== */
export const deleteJob = async (jobId) => {
  try {
    const token = localStorage.getItem("token");

    const response = await API.delete(`/jobs/${jobId}`, {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });

    return response.data;
  } catch (error) {
    console.error("Error deleting job:", error);
    throw error;
  }
};