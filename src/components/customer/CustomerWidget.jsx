import axios from "axios";
import { useEffect, useState } from "react";
import CustomerPolicyList from "./CustomerPolicyList";
import { useNavigate } from "react-router-dom";
import ViewPolicy from "./ViewPolicy";


const CustomerWidgets = () => {
  const navigate=useNavigate();
  const [label, setLabel] = useState([])
  const [data, setData] = useState([])

  const custStatApi="http://localhost:8080/api/customer/stat-customer"

  useEffect(() => {
    const userconfig = {
      headers: {
        'Authorization': "Bearer " + localStorage.getItem('token')
      }
    }
    const getAllStat = async () => {
      try {
        const response = await axios.get(custStatApi, userconfig)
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

  const addVehicle=()=>{
    navigate('/addvehicle')
  }
  
  const raiseClaim=()=>{
    navigate('/raiseClaim')
  }
  const viewPolicy=()=>{
    navigate('/selectpolicy')
  }
  const trackClaim=()=>{
    navigate('/trackclaim')
  }
  return (
    <>
      <div className="row g-4 mb-4">
        <div className="col-md-3">
          <div className="card border-0 shadow-sm">
            <div className="card-body text-center">
              <h2 className="text-primary">{data.length>0?data[0]:0}</h2>
              <p className="mb-0">{label.length>0?label[0]:0}</p>
            </div>
          </div>
        </div>

        <div className="col-md-3">
          <div className="card border-0 shadow-sm">
            <div className="card-body text-center">
              <h2 className="text-success">{data.length>1?data[1]:1}</h2>
              <p className="mb-0">{label.length>1?label[1]:1}</p>
            </div>
          </div>
        </div>

        <div className="col-md-3">
          <div className="card border-0 shadow-sm">
            <div className="card-body text-center">
              <h2 className="text-primary">{data.length>2?data[2]:2}</h2>
              <p className="mb-0">{label.length>2?label[2]:2}</p>
            </div>
          </div>
        </div>

        <div className="col-md-3">
          <div className="card border-0 shadow-sm">
            <div className="card-body text-center">
              <h2 className="text-warning">{data.length>3?data[3]:3}</h2>
              <p className="mb-0">{label.length>3?label[3]:3}</p>
            </div>
          </div>
        </div>
      </div>

      
      <div className="card border-0 shadow-sm mb-4">
        <div className="card-body">
          <h5 className="mb-4">Operations</h5>

          <div className="row g-3">
            <div className="col-md-3">
              <button className="btn btn-light border w-100 py-4" onClick={()=>addVehicle()}>
                <i className="bi bi-car-front fs-3"></i>
                <br />
                Add Vehicle
              </button>
            </div>

            <div className="col-md-3">
              <button className="btn btn-light border w-100 py-4" onClick={()=>viewPolicy()}>
                <i className="bi bi-file-earmark-text fs-3" ></i>
                <br />
                View Policies
              </button>
            </div>

            <div className="col-md-3">
              <button className="btn btn-light border w-100 py-4" onClick={()=>trackClaim()}>
                <i className="bi bi-search fs-3"></i>
                <br />
                Track Claim
              </button>
            </div>

            <div className="col-md-3">
              <button className="btn btn-light border w-100 py-4" onClick={()=>raiseClaim()} >
                <i className="bi bi-clipboard-plus fs-3"></i>
                <br />
                Raise Claim
              </button>
            </div>
          </div>
        </div>
      </div>
      <ViewPolicy/>
    </>
  );
};

export default CustomerWidgets;