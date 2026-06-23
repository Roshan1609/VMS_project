import AdminSidebar from "../components/admin/AdminSidebar"
import AdminWidget from "../components/admin/AdminWidget"
import NavbarAdmin from "../components/Navbar-Admin"
import OfficerOnboard from "../components/officer/OfficerOnboard"

const AdminDashboard=()=>{

    return(
        <div className="container-fluid">
      <div className="row min-vh-100">
      <AdminSidebar/>
        <div className="col-md-10 p-0"
          style={{ backgroundColor: "#f5f7fb" }}>
          <NavbarAdmin />
          <div className="p-4">
            <AdminWidget/>
          </div>
        </div>
      </div>
    </div>
        
        
    )
}
export default AdminDashboard