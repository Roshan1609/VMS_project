import { Link } from "react-router-dom";

const Navbar = () => {
  return (
    <nav className="navbar navbar-expand-lg home-navbar shadow-sm py-3">
      <div className="container">
        <Link to="/" className="navbar-brand d-flex align-items-center gap-2">
          <div className="logo-circle">🚗</div>
          <span className="brand-text">
            Auto Zen
          </span>
        </Link>
        <div className="collapse navbar-collapse show">
          <ul className="navbar-nav ms-auto gap-4">
            <li className="nav-item">
              <Link to="/" className="nav-link">
                Home
              </Link>
            </li>
            <li className="nav-item">
              <Link to="/customer-signup" className="nav-link">
                Signup
              </Link>
            </li>
            <li className="nav-item">
              <Link
                to="/login"
                className="nav-link login-btn"
              >
                Login
              </Link>
            </li>
          </ul>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;