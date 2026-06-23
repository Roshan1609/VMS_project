import { useNavigate } from "react-router-dom";

const OfficerSidebar = () => {
  const navigate = useNavigate()
  const logout = () => {
    localStorage.clear()
    navigate("/login")

  }
  const username = localStorage.getItem('username')
  return (
    <div
      className="col-md-2 text-white p-0 officer-sidebar"
      style={{
        background: "linear-gradient(180deg, #6d28d9 0%, #5b21b6 100%)",
        minHeight: "100vh"
      }}
    >
      <div className="text-center py-4 border-bottom">
        <i className="bi bi-person-circle fs-1"></i>
        <h2 className="mt-2">{username}</h2>
        <h5 className="mt-2">Officer</h5>

      </div>

      <ul className="nav flex-column p-3">

        <li className="nav-item">
          <a href="#" className="nav-link text-white">
            <i className="bi bi-speedometer2 me-2"></i>
            Dashboard
          </a>
        </li>
        <li className="nav-item">
          <a href="#" className="nav-link text-white" onClick={() => logout()}>
            <i className="bi bi-box-arrow-right me-2"></i>
            Logout
          </a>
        </li>
      </ul>
    </div>
  );
};

export default OfficerSidebar;