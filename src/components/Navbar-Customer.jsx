import { Link, useNavigate } from "react-router-dom";
import { useState } from "react";

const NavbarCustomer = () => {
    const navigate = useNavigate();
    const [showModal, setShowModal] = useState(false);

    const logout = () => {
        localStorage.clear();
        navigate("/login");
    };
    return (
        <>
            <nav className="navbar navbar-expand-lg customer-navbar">
                <div className="container">
                    <Link to="/customer"className="navbar-brand d-flex align-items-center gap-2">
                        <div className="customer-logo">🚗</div>
                        <span className="customer-brand">Auto Zen</span>
                    </Link>
                    <div className="d-flex align-items-center flex-grow-1">
                        <ul className="navbar-nav flex-row gap-4 ms-auto me-4">
                            <li className="nav-item">
                                <Link to="/" className="nav-link customer-link">
                                    Home
                                </Link>
                            </li>
                            <li className="nav-item">
                                <Link to="/customer"className="nav-link customer-link">
                                    Dashboard
                                </Link>
                            </li>
                        </ul>
                        <div className="d-flex align-items-center gap-3">
                            <button className="btn logout-btn"
                                onClick={() => setShowModal(true)}>
                                Logout
                            </button>
                        </div>
                    </div>
                </div>
            </nav>

            {showModal && (
                <div className="modal fade show"
                    style={{ display: "block", backgroundColor: "rgba(0,0,0,0.5)" }}
                    tabIndex="-1">
                    <div className="modal-dialog modal-dialog-centered">
                        <div className="modal-content">
                            <div className="modal-header">
                                <h5 className="modal-title">
                                    Confirm Logout
                                </h5>
                                <button type="button" className="btn-close"
                                    onClick={() => setShowModal(false)}
                                ></button>
                            </div>
                            <div className="modal-body">
                                <p>
                                    Are you sure you want to log out?
                                </p>
                            </div>
                            <div className="modal-footer">
                                <button type="button" className="btn btn-secondary"
                                    onClick={() => setShowModal(false)}>
                                    No
                                </button>
                                <button type="button" className="btn btn-danger"
                                    onClick={logout}
                                >
                                    Yes
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            )}
        </>
    );
};

export default NavbarCustomer;