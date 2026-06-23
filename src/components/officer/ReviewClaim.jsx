import axios from "axios";
import { useEffect, useState } from "react";
import NavbarOfficer from "../Navbar-Officer";

const ReviewClaim = () => {

    const [claim, setClaim] = useState([]);
    const [Currentpage, setCurrentpage] = useState(0);
    const [totalpages, setTotalpages] = useState(0);
    const [size] = useState(2);
    const [arry, setArry] = useState([]);

    const getApi = "http://localhost:8080/api/claim/get-pending";
    const pendingApi = "http://localhost:8080/api/claim/update/approved/";
    const rejectApi = "http://localhost:8080/api/claim/update/rejected/";

    useEffect(() => {

        const pending = async () => {

            const userconfig = {
                headers: {
                    Authorization: "Bearer " + localStorage.getItem("token")
                }
            };
            try {
                const response = await axios.get(`${getApi}?page=${Currentpage}&size=${size}`, userconfig);
                console.log(response.data);
                setClaim(response.data.data);
                const pages = response.data.totalPages || 0;
                setTotalpages(pages);
                setArry(Array.from({ length: pages }));
            }
            catch (err) {
                console.error(err);
            }
        };
        pending();
    }, [Currentpage, size]);

    const approve = async (id) => {
        const userconfig = {
            headers: {
                Authorization: "Bearer " + localStorage.getItem("token")
            }
        };
        try {
            await axios.put(pendingApi + id, {}, userconfig);
            setClaim(claim.filter((c) => c.id !== id));
        } catch (err) {
            console.error(err);
        }
    };
    const reject = async (id) => {
        const userconfig = {
            headers: {
                Authorization: "Bearer " + localStorage.getItem("token")
            }
        };
        try {
            await axios.put(rejectApi + id, {}, userconfig);
            setClaim(claim.filter((c) => c.id !== id));
        }
        catch (err) {
            console.error(err);
        }
    };
    return (
        <>
            <NavbarOfficer />
            <div className="review-claim-page">

                <h1>Pending Claims</h1>

                <div className="table-responsive">

                    <table className="table">

                        <thead>

                            <tr>
                                <th>#</th>
                                <th>Claim ID</th>
                                <th>Package Name</th>
                                <th>Claim Amount</th>
                                <th>Actions</th>
                            </tr>

                        </thead>

                        <tbody>

                            {
                                claim.length > 0 ? (
                                    claim.map((c, index) => (
                                        <tr key={c.id}>
                                            <td>
                                                {(index + 1) + (Currentpage * size)}
                                            </td>
                                            <td>
                                                {c.id}
                                            </td>
                                            <td>
                                                {c.packageName}
                                            </td>
                                            <td>
                                                ₹{c.premiumAmount}
                                            </td>
                                            <td>
                                                <button className="approve-btn"
                                                    onClick={() => approve(c.id)}>
                                                    APPROVE
                                                </button>

                                                <button className="reject-btn ms-2"
                                                    onClick={() => reject(c.id)}>
                                                    REJECT
                                                </button>
                                            </td>
                                        </tr>
                                    ))):(
                                    <tr>
                                        <td colSpan="5" className="text-center py-4">
                                            No Pending Claims Found
                                        </td>
                                    </tr>
                                )
                            }
                        </tbody>
                    </table>
                </div>
                <nav>
                    <ul className="pagination justify-content-center">
                        <li className="page-item">
                            <button className="page-link"
                                disabled={Currentpage === 0}
                                onClick={() => setCurrentpage(Currentpage - 1)}>
                                Previous
                            </button>
                        </li>
                        {
                            arry.map((_, index) => (
                                <li key={index} className={`page-item ${Currentpage === index
                                    ? "active"
                                    : ""}`}>
                                    <button className="page-link"
                                        onClick={() => setCurrentpage(index)}>
                                        {index + 1}
                                    </button>
                                </li>
                            )
                            )
                        }
                        <li className="page-item">
                            <button
                                className="page-link"
                                disabled={
                                    Currentpage === totalpages - 1
                                }
                                onClick={() => setCurrentpage(Currentpage + 1)}>
                                Next
                            </button>
                        </li>
                    </ul>
                </nav>
            </div>
        </>
    );

};

export default ReviewClaim;