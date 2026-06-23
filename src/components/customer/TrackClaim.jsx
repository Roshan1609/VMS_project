import axios from "axios"
import { useEffect, useState } from "react"
import NavbarCustomer from "../Navbar-Customer"

const TrackClaim=()=>{
   const [ claim, setClaim] = useState([])

    const viewApi = "http://localhost:8080/api/claim/get-claims"

    useEffect(() => {

        const userconfig = {
            headers: {
                Authorization: "Bearer " + localStorage.getItem("token")
            }
        }

        const claim = async () => {
            try {
                const response = await axios.get(viewApi, userconfig)
                setClaim(response.data)  
                console.log(response.data)
            }
            catch (err) {
                console.log("Error fetching Claim:", err)
            }
        }

        claim()

    }, [])

    return (
        <>
        <NavbarCustomer/>
        <div className="container mt-4">

            <h2 className="text-center mb-4 fw-bold">
                Claim List
            </h2>

            <div className="card shadow-lg p-3">

                <div className="table-responsive">

                    <table className="table table-hover table-bordered align-middle">

                        <thead className="table-dark text-center">
                            <tr>
                                <th>#</th>
                                <th>Claim ID</th>
                                <th>Description</th>
                                <th>Premium Amount</th>
                                <th>Claim Status</th>
                                <th>Vehicle Model</th>
                                <th>Customer Name</th>
                            </tr>
                        </thead>

                        <tbody className="text-center">

                            {
                                claim.length > 0 ? (
                                    claim.map((c, index) => (
                                        <tr key={index}>
                                            <td>{index + 1}</td>
                                           
                                            <td>{c.claimId}</td>
                                             <td>{c.claimDescription}</td>
                                            <td>{c.claimAmount}</td>
                                             <td>
                                                <span className={`badge ${
                                                    c.claimStatus === "APPROVED"
                                                        ? "bg-success"
                                                        : c.claimStatus === "PENDING"
                                                        ? "bg-warning text-dark"
                                                        : "bg-danger"
                                                }`}>
                                                    {c.claimStatus}
                                                </span>
                                            </td>
                                           
                                            <td>{c.Vname}</td>
                                            <td>{c.name}</td>
                                        </tr>
                                    ))
                                ) : (
                                    <tr>
                                        <td colSpan="4" className="text-muted">
                                            No Claim Found
                                        </td>
                                    </tr>
                                )
                            }

                        </tbody>

                    </table>

                </div>

            </div>
        </div>
        </>
    )
}
export default TrackClaim