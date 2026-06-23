import { Link, useNavigate } from "react-router-dom";

const NavbarAdmin = () => {

    const navigate = useNavigate();

    const logout = () => {
        localStorage.clear();
        navigate("/login");
    };

    const username = localStorage.getItem("username");
    return (
        <nav className="navbar navbar-expand-lg admin-navbar">
            <div className="container-fluid">
                <Link to="/" className="navbar-brand admin-brand">
                    <i className="bi bi-shield-lock-fill me-2"></i>
                    Auto Zen
                </Link>
                <button
                    className="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#navbarAdmin"
                >
                    <span className="navbar-toggler-icon"></span>
                </button>

                <div className="collapse navbar-collapse"id="navbarAdmin">
                    <ul className="navbar-nav me-auto">
                        <li className="nav-item">
                            <Link to="/"className="nav-link admin-link">
                                <i className="bi bi-house-door me-2"></i>
                                Home
                            </Link>
                        </li>
                        <li className="nav-item">
                            <Link to="/admin"className="nav-link admin-link" >
                                <i className="bi bi-house-door me-2"></i>
                                Dashboard
                            </Link>
                        </li>
                    </ul>
                    <div className="d-flex align-items-center gap-3">
                        <div className="admin-user-badge">
                            <i className="bi bi-person-circle me-2"></i>
                            Welcome, {username}
                        </div>
                        <button className="btn admin-logout-btn"
                            onClick={logout}>
                            <i className="bi bi-box-arrow-right me-2"></i>
                            Logout
                        </button>
                    </div>
                </div>
            </div>
        </nav>
    );
};

export default NavbarAdmin;