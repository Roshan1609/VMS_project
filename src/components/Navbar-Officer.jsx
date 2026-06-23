import { Link, useNavigate } from "react-router-dom";

const NavbarOfficer = () => {

    const navigate = useNavigate();

    const logout = () => {
        localStorage.clear();
        navigate("/login");
    };

    const username = localStorage.getItem("username");

    return (
        <nav className="navbar navbar-expand-lg customer-navbar">
            <div className="container">
                <Link to="/officer" className="navbar-brand d-flex align-items-center gap-2">
                    <div className="customer-logo">
                        🚗
                    </div>
                    <span className="customer-brand">
                        Auto Zen
                    </span>
                </Link>
                <div className="d-flex align-items-center flex-grow-1">
                    <ul className="navbar-nav flex-row gap-4 ms-auto me-4">
                        <li className="nav-item">
                            <Link to="/" className="nav-link customer-link">
                                Home
                            </Link>
                        </li>
                        <li className="nav-item">
                            <Link to="/officer"className="nav-link customer-link">
                                DashBoard
                            </Link>
                        </li>
                    </ul>

                    <div className="d-flex align-items-center gap-3">
                        <button className="btn logout-btn"
                            onClick={logout}>
                            Logout
                        </button>
                    </div>
                </div>
            </div>
        </nav>
    );
};

export default NavbarOfficer;