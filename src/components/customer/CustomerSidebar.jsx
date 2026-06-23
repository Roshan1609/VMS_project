import { useNavigate } from "react-router-dom";

const CustomerSidebar = () => {
  const navigate=useNavigate()
  const mypolicy=()=>{
    navigate('/viewPolicy')
  }
  const payment=()=>{
    navigate('/payment')
  }
  const activepolicy=()=>{
    navigate()
  }
  const logout = ()=>{
        localStorage.clear() 
        navigate("/login") 
    }
     const username = localStorage.getItem('username')
  return (
    <div className="col-md-2 customer-sidebar text-white p-0">
      <div className="text-center py-4 border-bottom">
        <i className="bi bi-person-circle fs-1"></i>
        <h5 className="mt-2">{username}</h5>
        <small>Customer</small>
      </div>

      <ul className="nav flex-column p-3">
        <li className="nav-item">
          <a  className="nav-link text-white">
            <i className="bi bi-speedometer2 me-2"></i>
            Dashboard
          </a>
        </li>
        <li className="nav-item">
          <a  className="nav-link text-white" onClick={()=>mypolicy()}>
            <i className="bi bi-file-earmark-text me-2" ></i>
            Policies
          </a>
        </li>

        <li className="nav-item">
          <a className="nav-link text-white" onClick={()=> payment()}>
            <i className="bi bi-credit-card me-2"></i>
            Payments
          </a>
        </li>
        <li className="nav-item">
          <a className="nav-link text-white" onClick={()=>logout()}>
            <i className="bi bi-box-arrow-right me-2"></i>
            Logout
          </a>
        </li>
      </ul>
    </div>
  );
};

export default CustomerSidebar;