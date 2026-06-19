import { Link } from "react-router-dom";

const Navbar = () => {
  return (
    <nav className="navbar navbar-light bg-light">
      <div className="container">
        
        <div>
          <Link className="btn btn-outline-primary me-2" to="/users">
            User List
          </Link>
          <Link className="btn btn-outline-success"  to="/add-user">
            Add User
          </Link>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;