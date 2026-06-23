import axios from "axios"
import { useEffect, useState } from "react"

const CustomerPolicyList = () => {

    const getApi = "http://localhost:8080/api/customer/customer-detail"
    const [policy, setPolicy] = useState([])
    const [page, setPage] = useState(0)
    const [size, setSize] = useState(10)

    useEffect(() => {
        const userconfig = {
            headers: {
                'Authorization': "Bearer " + localStorage.getItem('token')
            }
        }
        const getAll=()=>{
            const response = axios.get(getApi,userconfig)
            console.log(response.data)
        }
        getAll()
    }, [])
    return (
        <div className="container">
            <div className="row mt-4">
                <div className="col-sm-3"></div>
                <div className="col-md-6">
                    <table className="table">
                        <thead>
                            <tr>
                                <th scope="col">#</th>
                                <th scope="col">Policy Name</th>
                                <th scope="col">Policy Status</th>
                                <th scope="col">Remarks</th>
                                <th scope="col">Created At</th>

                            </tr>
                        </thead>
                        <tbody>
                            {
                            policy.map((p, index) => (
                            <tr key={index}>
                                <th scope="row"></th>
                                <td>{p.packageName}</td>
                                <td>{p.policyStatus}</td>
                                <td>{p.reviewRemarks}</td>
                                <td>{p.createdAt?.toString().split("T")[0]}</td>
                            </tr>
                        ))
                            }
                        </tbody>
                    </table>
                </div>
                <div className="col-sm-3"></div>
            </div>
        </div>
    )
}
export default CustomerPolicyList