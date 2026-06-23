import { useNavigate } from "react-router-dom";

const AdminSidebar = () => {

    const navigate = useNavigate();

    const logout = () => {
        localStorage.clear();
        navigate("/login");
    };

    const username =localStorage.getItem("username");

    return (
        <div className="col-md-2 text-white p-0 admin-sidebar">
            <div className="text-center py-4 border-bottom admin-profile">
                <i className="bi bi-shield-lock-fill admin-icon"></i>
                <h2 className="mt-2">{username}</h2>
                <h5 className="mt-2">Administrator</h5>
            </div>
            <ul className="nav flex-column p-3">
                <li className="nav-item">
                    <a className="nav-link text-white">
                        <i className="bi bi-speedometer2 me-2"></i>
                        Dashboard
                    </a>
                </li>
                <li className="nav-item">
                    <a className="nav-link text-white"
                        onClick={() => logout()}>
                    <i className="bi bi-box-arrow-right me-2"></i>
                        Logout
                    </a>
                </li>
            </ul>

        </div>

    );
};

export default AdminSidebar;