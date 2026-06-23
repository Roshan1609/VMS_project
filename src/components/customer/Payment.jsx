import axios from "axios"
import { useEffect, useState } from "react"
import { useNavigate } from "react-router-dom"
import NavbarCustomer from "../Navbar-Customer"

const Payment = () => {
    const [payment, setPayment] = useState([])
    const [Currentpage, setCurrentpage] = useState(0)
    const [totalpages, setTotalpages] = useState()
    const [size, setsize] = useState(5)
    const [arry, setArry] = useState([])
    let count = 0

    const getApi = "http://localhost:8080/api/proposal/get-approved"

    useEffect(() => {
        const pending = async () => {
            const userconfig = {
                headers: {
                    'Authorization': "Bearer " + localStorage.getItem('token')
                }
            }
            try {
                const response = await axios.get(getApi + `?page=${Currentpage}&size=${size}`, userconfig)
                console.log(response.data)
                setPayment(response.data.data)
                const pages = response.data.totalPages;
                setTotalpages(pages);
                setArry(Array.from({ length: pages }));

            }
            catch (err) {
                setErrmsg("Reviewing Failed")
            }
        }
        pending()
    }, [Currentpage])

    const navigate = useNavigate();

    const handlePayment = async(proposalId) => {
         try {
        const userconfig = {
            headers: {
                Authorization:
                    "Bearer " + localStorage.getItem("token")
            }
        };
        await axios.put(`http://localhost:8080/api/proposal/activate/${proposalId}`,{},userconfig);
        navigate("/payment-success", {
            state: { proposalId }
        });

    } catch (err) {
        console.log(err);
        alert("Payment failed");
    }

        navigate("/payment-success", {
            state: {
                proposalId: proposalId
            }
        });
    };
    return (
        <>
        <NavbarCustomer/>
        <div className="payment-page">
            <h1>Payment Page</h1>
            <table className="table">
                <thead>
                    <tr>
                        <th scope="col">#</th>
                        <th scope="col">Proposal ID</th>
                        <th scope="col">Customer Name</th>
                        <th scope="col">Vehicle ID</th>
                        <th scope="col">Package Name</th>
                        <th scope="col">Action</th>

                    </tr>
                </thead>
                <tbody>
                    {
                        payment.map((p, index) => (
                            <tr key={index} className="col-mt-4">
                                <th scope="row">{(index + 1) + (Currentpage * size)}</th>
                                <td>{p.id}</td>
                                <td>{p.name}</td>
                                <td>{p.vehicleid}</td>
                                <td>{p.packageName}</td>
                                <td>
                                    <button
                                        className="btn btn-success"
                                        onClick={() => handlePayment(p.id)}>
                                        Pay
                                    </button>
                                </td>
                            </tr>
                        ))
                    }

                </tbody>

            </table>
            <nav aria-label="Page navigation example">
                <ul className="pagination justify-content-center">
                    <li className="page-item">
                        <button className="page-link" disabled={Currentpage === 0}
                            onClick={() => setCurrentpage(Currentpage - 1)}>Previous</button>
                    </li>

                    {
                        arry.map((_, index) => (
                            <li className="page-item" key={index} >
                                <button className="page-link" onClick={() => setCurrentpage(index)}> {count = count + 1}
                                </button>
                            </li>
                        ))
                    }
                    <li className="page-item">
                        <button className="page-link" disabled={Currentpage === (totalpages - 1)}
                            onClick={() => setCurrentpage(Currentpage + 1)}>Next</button></li>
                </ul>
            </nav>
        </div>
        </>
    )
}
export default Payment
