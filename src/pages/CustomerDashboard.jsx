
import CustomerSidebar from "../components/customer/CustomerSidebar";
import CustomerWidgets from "../components/customer/CustomerWidget";
import NavbarCustomer from "../components/Navbar-Customer";

const CustomerDashboard = () => {
  return (
    <div className="container-fluid">
      <div className="row min-vh-100">
      <CustomerSidebar/>

        <div className="col-md-10 p-0"
          style={{ backgroundColor: "#f5f7fb" }}>
          <NavbarCustomer />

          <div className="p-4">
            <CustomerWidgets/>
          </div>
        </div>
      </div>
    </div>
    
  );
};

export default CustomerDashboard;