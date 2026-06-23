import NavbarOfficer from "../components/Navbar-Officer";
import OfficerSidebar from "../components/officer/OfficerSidebar";
import OfficerWidgets from "../components/officer/OfficerWidget";
import PolicyList from "../components/officer/PolicyList";


const OfficerDashboard = () => {
  return (
    <div className="container-fluid">
      <div className="row min-vh-100">
        <OfficerSidebar />
        <div className="col-md-10 p-0"
          style={{ backgroundColor: "#f4f7fc" }}>
          <NavbarOfficer />

          <div className="p-4">
            <OfficerWidgets/>

            <div className="card border-0 shadow-sm mt-4">
              <div className="card-header bg-white">
                <h5 className="mb-0">Recent Policies</h5>
              </div>
              <div className="card-body">
                <PolicyList/>
              </div>
            </div>
          </div>
        </div>

      </div>
    </div>
  );
};

export default OfficerDashboard;