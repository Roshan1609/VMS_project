import { useEffect, useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import { getAll } from "../../store/action/PolicyAction";

const PolicyList = () => {

    const dispatch = useDispatch();

    const [Currentpage, setCurrentpage] = useState(0);
    const [size] = useState(5);
    const [arry, setArry] = useState([]);

    const {policy,TotalPages,TotalRecords} = useSelector(state => state.policy);

    useEffect(() => {
        dispatch(
            getAll(Currentpage, size)
        );
    }, [dispatch, Currentpage, size]);

    useEffect(() => {
        setArry(
            Array.from({
                length: TotalPages || 0
            })
        );

    }, [TotalPages]);

    return (

        <div className="policy-page">

            <div className="container-fluid">

                <div className="policy-section">

                    <div className="policy-topbar">
                        <div>
                            <h2 className="policy-title">
                                Policy Management
                            </h2>
                            <p className="policy-subtitle">
                                View and manage all issued insurance policies
                            </p>
                        </div>
                        <div className="policy-count-card">
                            <span>
                                {TotalRecords}
                            </span>
                            <small>
                                Total Policies
                            </small>
                        </div>
                    </div>
                    <div className="policy-table-wrapper">
                        <div className="table-responsive">
                            <table className="table policy-table">
                                <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Proposal ID</th>
                                        <th>Customer Name</th>
                                        <th>Vehicle Number</th>
                                        <th>Created Date</th>
                                        <th>Policy Name</th>
                                        <th>Premium Amount</th>
                                    </tr>

                                </thead>

                                <tbody>
                                    {
                                        policy?.length > 0 ? (
                                            policy.map((p,index) => (
                                                    <tr key={index}>
                                                        <td>
                                                            {
                                                                (index + 1) +
                                                                (Currentpage * size)
                                                            }
                                                        </td>
                                                        <td>
                                                            <strong>
                                                                {p.proposalId}
                                                            </strong>
                                                        </td>
                                                        <td>
                                                            {p.customerName}
                                                        </td>
                                                        <td>
                                                            {p.vehicleNumber}
                                                        </td>
                                                        <td>
                                                            {p.createdAt?.split("T")[0]}
                                                        </td>
                                                        <td>
                                                            {p.policyName}
                                                        </td>
                                                        <td className="premium-column">
                                                            ₹{p.premiumAmount}
                                                        </td>

                                                    </tr>
                                                )
                                            )):(
                                            <tr>
                                                <td
                                                    colSpan="7"
                                                    className="text-center py-4"
                                                >
                                                    No Policies Found
                                                </td>
                                            </tr>
                                        )
                                    }
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <nav aria-label="Page navigation" className="mt-4 mb-4">
                        <ul className="pagination justify-content-center">
                            <li className="page-item">
                                <button className="page-link"
                                    disabled={Currentpage === 0}
                                    onClick={() =>
                                        setCurrentpage(
                                            Currentpage - 1
                                        )
                                    }
                                >
                                    Previous
                                </button>

                            </li>

                            {
                                arry.map((_, index) => (
                                        <li
                                            key={index}
                                            className={`page-item ${
                                                Currentpage === index? "active": ""}`}>
                                            <button className="page-link"
                                                onClick={() =>setCurrentpage(index)}>
                                                {index + 1}
                                            </button>
                                        </li>
                                    )
                                )
                            }
                            <li className="page-item">
                                <button className="page-link"
                                    disabled={
                                        Currentpage ===TotalPages - 1
                                    }
                                    onClick={() =>
                                        setCurrentpage(Currentpage + 1)}>
                                    Next
                                </button>
                            </li>
                        </ul>
                    </nav>
                </div>
            </div>
        </div>
    );
};

export default PolicyList;