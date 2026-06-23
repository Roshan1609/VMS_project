import axios from "axios";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
const OfficerWidgets = () => {
  const [label, setLabel] = useState([])
  const [data, setData] = useState([])

  const statApi = "http://localhost:8080/api/policy/stat-officer"
  const navigate=useNavigate()
  useEffect(() => {
    const userconfig = {
      headers: {
        'Authorization': "Bearer " + localStorage.getItem('token')
      }
    }
    const getAllStat = async () => {
      try {
        const response = await axios.get(statApi, userconfig)
        console.log(response.data)
        setLabel(response.data.label)
        setData(response.data.count)

      }
      catch (err) {
        console.error("API error:", err);
      }
    }
    getAllStat()

  }, [])
  const reviewpolicy=()=>{
    navigate('/review-policy')
  }
  const reviewClaim=()=>{
    navigate('/review-claim')
  }
  return (
    <>
      {/* Statistics */}
      <div className="row g-4 mb-4">
        <div className="col-md-3">
          <div className="card border-0 shadow-sm h-100">
            <div className="card-body text-center">
              <h2 className="text-primary">{data.length > 0 ? data[0] : 0}</h2>
              <p className="mb-0">{label.length > 0 ? label[0] : 0}</p>
            </div>
          </div>
        </div>

        <div className="col-md-3">
          <div className="card border-0 shadow-sm h-100">
            <div className="card-body text-center">
              <h2 className="text-warning">{data.length > 1 ? data[1] : 1}</h2>
              <p className="mb-0">{label.length > 1 ? label[1] : 1}</p>
            </div>
          </div>
        </div>

        <div className="col-md-3">
          <div className="card border-0 shadow-sm h-100">
            <div className="card-body text-center">
              <h2 className="text-success">{data.length > 2 ? data[2] : 2}</h2>
              <p className="mb-0">{label.length > 2 ? label[2] : 2}</p>
            </div>
          </div>
        </div>

        <div className="col-md-3">
          <div className="card border-0 shadow-sm h-100">
            <div className="card-body text-center">
              <h2 className="text-danger">{data.length > 3 ? data[3] : 3}</h2>
              <p className="mb-0">{label.length > 3 ? label[3] : 3}</p>
            </div>
          </div>
        </div>
      </div>

      {/* Quick Actions */}
      <div className="card border-0 shadow-sm">
        <div className="card-body">
          <h5 className="mb-4">Quick Actions</h5>

          <div className="row g-3">
            <div className="col-md-3">
              <button className="btn btn-light border w-100 py-4" onClick={()=>reviewpolicy()}>
                <i className="bi bi-file-earmark-plus fs-3"></i>
                <br />
                Review Proposals
              </button>
            </div>
            <div className="col-md-3">
              <button className="btn btn-light border w-100 py-4" onClick={()=>reviewClaim()}>
                <i className="bi bi-clipboard-check fs-3"></i>
                <br />
                Review Claims
              </button>
            </div>
          </div>
        </div>
      </div>
    </>
  );
};

export default OfficerWidgets;