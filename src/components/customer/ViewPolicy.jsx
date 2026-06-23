import axios from "axios";
import { useEffect, useState } from "react";
import NavbarCustomer from "../Navbar-Customer";

const ViewPolicy = () => {

    const [proposal, setProposal] = useState([]);
    const [statusFilter, setStatusFilter] = useState("");

    const viewApi = "http://localhost:8080/api/proposal/get-customer";

    useEffect(() => {

        const userconfig = {
            headers: {
                Authorization:
                    "Bearer " + localStorage.getItem("token")
            }
        };

        const view = async () => {
            try {

                const response = await axios.get(
                    viewApi,
                    userconfig
                );

                setProposal(response.data);
                console.log(response.data);

            } catch (err) {
                console.log("Error fetching policy:",err);
            }
        };
        view();
    }, []);

    const filteredPolicies = statusFilter === ""? proposal: proposal.filter((p) =>p.proposalStatus?.toUpperCase() ===statusFilter.toUpperCase());
    return (
    <>
        <div className="container-fluid px-4 mt-4">

            <h2 className="text-center mb-4 fw-bold">
                Policy List
            </h2>


            <div className="row justify-content-center mb-3">

                <div className="col-xl-10 col-lg-11">

                    <div className="card shadow-sm border-0">

                        <div className="card-body">

                            <div className="row g-3 align-items-end">

                                <div className="col-md-6">

                                    <label className="form-label fw-semibold">
                                        Filter By Status
                                    </label>

                                    <select className="form-select"
                                        value={statusFilter}
                                        onChange={(e) =>setStatusFilter(e.target.value)
                                        }>
                                        <option value="">
                                            All Status
                                        </option>

                                        <option value="ACTIVE">
                                            Active
                                        </option>

                                        <option value="APPROVED">
                                            Approved
                                        </option>

                                        <option value="PENDING">
                                            Pending
                                        </option>

                                        <option value="REJECTED">
                                            Rejected
                                        </option>

                                    </select>

                                </div>

                                <div className="col-md-3">

                                    <button
                                        className="btn btn-secondary w-100"
                                        onClick={() =>setStatusFilter("")}>
                                        Clear Filter
                                    </button>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>

            </div>


            <div className="row justify-content-center">

                <div className="col-xl-10 col-lg-11">

                    <div className="card shadow-lg border-0 p-3">

                        <div className="table-responsive">

                            <table className="table table-hover table-bordered align-middle">

                                <thead className="table-dark text-center">

                                    <tr>
                                        <th>Proposal ID</th>
                                        <th>Name</th>
                                        <th>Vehicle Model</th>
                                        <th>Package Name</th>
                                        <th>Proposal Status</th>
                                    </tr>

                                </thead>

                                <tbody className="text-center">

                                    {
                                        filteredPolicies.length > 0 ? (

                                            filteredPolicies.map((p, index) => (
                                                    <tr key={index}>
                                                        <td>
                                                            {index + 1}
                                                        </td>
                                                        <td>
                                                            {p.name}
                                                        </td>
                                                        <td>
                                                            {p.Vname}
                                                        </td>
                                                        <td>
                                                            {p.packageName}
                                                        </td>
                                                        <td>
                                                            <span
                                                                className={`badge ${p.proposalStatus === "ACTIVE"? "bg-primary"
                                                                        : p.proposalStatus === "APPROVED" ? "bg-success"
                                                                        : p.proposalStatus === "PENDING"? "bg-warning text-dark": "bg-danger"
                                                                }`}>
                                                                {p.proposalStatus}
                                                            </span>
                                                        </td>
                                                    </tr>
                                                )
                                            )
                                        ) : (
                                            <tr>
                                                <td colSpan="5" className="text-muted text-center">
                                                    No Policies Found
                                                </td>
                                            </tr>
                                        )
                                    }
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        </>
    );
};

export default ViewPolicy;