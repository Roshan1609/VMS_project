import axios from "axios";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import AdminChart from "./AdminChart";

const AdminWidget = () => {
    const [label, setLabel] = useState([])
    const [data, setData] = useState([])

    const navigate = useNavigate()
    useEffect(() => {
        const userconfig = {
            headers: {
                'Authorization': "Bearer " + localStorage.getItem('token')
            }
        }
        const getAllStat = async () => {
            try {
                const response = await axios.get(statApi, userconfig)
                console.log(response.data)
                setLabel(response.data.label)
                setData(response.data.count)

            }
            catch (err) {
            }
        }
        getAllStat()

    }, [])
    const officerOnboard = () => {
        navigate('/officerOn')
    }
    const allpolicy = () => {
        navigate('/allpolicy')
    }
    return (
        <>
            <div className="admin-widget-card">
                <div className="admin-widget-header">
                    <h4>Quick Actions</h4>
                    <p>
                        Manage policies and officers from one place
                    </p>
                </div>
                <div className="row g-4">
                    <div className="col-md-6">
                        <button className="admin-action-btn officer-btn"
                            onClick={() => officerOnboard()}>
                            <div className="action-icon">
                                <i className="bi bi-person-plus-fill"></i>
                            </div>
                            <div>
                                <h6>Officer Onboard</h6>
                                <span>
                                    Register and manage officers
                                </span>
                            </div>
                        </button>
                    </div>
                    <div className="col-md-6">
                        <button className="admin-action-btn policy-btn"
                            onClick={() => allpolicy()}>
                            <div className="action-icon">
                                <i className="bi bi-file-earmark-text-fill"></i>
                            </div>
                            <div>
                                <h6>View Policies</h6>
                                <span>
                                    Access all policy records
                                </span>
                            </div>
                        </button>
                    </div>
                </div>
            </div>
            <AdminChart />
        </>
    )
};

export default AdminWidget;