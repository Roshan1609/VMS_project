import axios from "axios"
import { useEffect, useState } from "react"
import NavbarOfficer from "../Navbar-Officer"

const ReviewPolicy = () => {

    const [proposal, setProposal] = useState([])
    const [Currentpage, setCurrentpage] = useState(0)
    const [totalpages, setTotalpages] = useState()
    const [size, setsize] = useState(5)
    const [arry, setArry] = useState([])
    let count = 0

    const getApi = "http://localhost:8080/api/proposal/get-pending"
    const pendingApi = "http://localhost:8080/api/proposal/status/approved/"
    const rejectApi = "http://localhost:8080/api/proposal/status/rejected/"

    useEffect(() => {
        const pending = async () => {
            const userconfig = {
                headers: {
                    'Authorization': "Bearer " + localStorage.getItem('token')
                }
            }
            try {
                const response = await axios.get(
                    getApi + `?page=${Currentpage}&size=${size}`,
                    userconfig
                )

                console.log(response.data)

                setProposal(response.data.data)

                const pages = response.data.totalPages
                setTotalpages(pages)
                setArry(Array.from({ length: pages }))

            }
            catch (err) {
                setErrmsg("Reviewing Failed")
            }
        }

        pending()

    }, [Currentpage])

    const approve = async (id) => {

        const userconfig = {
            headers: {
                'Authorization': "Bearer " + localStorage.getItem('token')
            }
        }

        try {
            await axios.put(pendingApi + id, userconfig)
        }
        catch (err) {
            console.error(err)
        }
    }

    const reject = async (id) => {

        const userconfig = {
            headers: {
                'Authorization': "Bearer " + localStorage.getItem('token')
            }
        }

        try {
            await axios.put(rejectApi + id, userconfig)
        }
        catch (err) {
            console.error(err)
        }
    }

    return (
        <>
            <NavbarOfficer />
            <div className="review-policy-page">


                <div className="review-header">

                    <h1>Policy Review Dashboard</h1>

                    <p>
                        Review and approve pending customer policy applications
                    </p>

                </div>


                <div className="review-table-card">

                    <div className="table-responsive">

                        <table className="table review-table align-middle">

                            <thead>
                                <tr>
                                    <th scope="col">#</th>
                                    <th scope="col">Proposal ID</th>
                                    <th scope="col">Customer Name</th>
                                    <th scope="col">Vehicle ID</th>
                                    <th scope="col">Package Name</th>
                                    <th scope="col">Status Check</th>
                                </tr>
                            </thead>

                            <tbody>
                                {
                                    proposal.map((p, index) => (
                                        <tr key={index}>
                                            <th scope="row">{(index + 1) + (Currentpage * size)}
                                            </th>
                                            <td>{p.id}</td>
                                            <td>{p.name}</td>
                                            <td>{p.vehicleid}</td>
                                            <td>{p.packageName}</td>
                                            <td>
                                                <button onClick={() => approve(p.id)}>
                                                    APPROVED
                                                </button>
                                                &nbsp;&nbsp;
                                                <button onClick={() => reject(p.id)}>
                                                    REJECTED
                                                </button>
                                            </td>
                                        </tr>
                                    ))
                                }
                            </tbody>
                        </table>
                    </div>
                </div>
                <nav aria-label="Page navigation example"className="mt-4">
                    <ul className="pagination justify-content-center">
                        <li className="page-item">
                            <button className="page-link"
                                disabled={Currentpage === 0}
                                onClick={() =>setCurrentpage(Currentpage - 1)}>
                                Previous
                            </button>
                        </li>
                        {
                            arry.map((_, index) => (
                                <li className="page-item" key={index}>
                                    <button className="page-link"
                                        onClick={() =>setCurrentpage(index)}>
                                        {count = count + 1}
                                    </button>
                                </li>
                            ))
                        }
                        <li className="page-item">
                            <button className="page-link"
                                disabled={
                                    Currentpage === (totalpages - 1)
                                }
                                onClick={() =>setCurrentpage(Currentpage + 1)}>
                                Next
                            </button>
                        </li>
                    </ul>
                </nav>
            </div>
        </>
    )
}

export default ReviewPolicy