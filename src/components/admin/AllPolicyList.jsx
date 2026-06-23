import axios from "axios";
import { useEffect, useState } from "react";
import NavbarAdmin from "../Navbar-Admin";

const AllPolicy = () => {
    const [policy, setPolicy] = useState([]);
    const [Currentpage, setCurrentPage] = useState(0);
    const [size] = useState(5);
    const [totalpages, setTotalpages] = useState(0);
    const [arry, setArry] = useState([]);

    const [deletemsg, setdeletemsg] = useState();

    const [searchPackage, setSearchPackage] = useState("");
    const [sortOrder, setSortOrder] = useState("");

    const [tempNum, setTempNum] = useState(0);

    const getApi = "http://localhost:8080/api/policy/all/v2";
    const deletApi = "http://localhost:8080/api/proposal/soft-delete/";

    useEffect(() => {
        const getAllPolicies = async () => {
            try {
                const userconfig = {
                    headers: {
                        Authorization:"Bearer " + localStorage.getItem("token"),
                    },
                };

                const response = await axios.get(`${getApi}?page=${Currentpage}&size=${size}`,userconfig);
                console.log(response.data);
                setPolicy(response.data.list || []);
                const pages = response.data.size
                setTotalpages(pages);
                setArry(Array.from({ length: pages }));
            } 
            catch (err) {
                console.error(err);
            }
        };
        getAllPolicies();
    }, [Currentpage, tempNum, size]);

    const onDelete = async (id) => {
        try {
            await axios.delete(deletApi + id);

            const temparry = policy.filter((p) => p.id !== id);
            setPolicy(temparry);
            setdeletemsg("Policy deleted from the system");
        } 
        catch (err) {
            console.error(err);
        }
    };

    const filteredPolicies = [...policy].filter((p) =>p.packageName?.toLowerCase().includes(searchPackage.toLowerCase()))
        .sort((a, b) => {
            if (sortOrder === "asc") {
                return a.id - b.id;
            }
            if (sortOrder === "desc") {
                return b.id - a.id;
            }})

    return (
        <>
        <NavbarAdmin/>
        <div className="all-policy-page container mt-3">
            <h1>All Policy List</h1>
            {
            deletemsg && (
                <div className="alert alert-success alert-dismissible fade show" role="alert">
                    {deletemsg}
                    <button type="button"
                        className="btn-close"
                        data-bs-dismiss="alert"></button>
                </div>
            )}
            <div className="card mb-4"
                style={{ padding: "15px" }}>
                <div className="row g-3">
                    <div className="col-md-6">
                        <input type="text" className="form-control" placeholder="Filter by Package Name"
                            value={searchPackage}
                            onChange={(e) =>setSearchPackage(e.target.value)}/>
                    </div>
                    <div className="col-md-3">
                        <select className="form-select" value={sortOrder}
                            onChange={(e) =>setSortOrder(e.target.value)}>
                            <option value="">Sort By ID</option>
                            <option value="asc">ID Ascending</option>
                            <option value="desc">ID Descending</option>
                        </select>
                    </div>

                    <div className="col-md-3">
                        <button className="btn btn-secondary w-100"
                            onClick={() => {setSearchPackage("");setSortOrder("");}}>
                            Clear Filters
                        </button>
                    </div>
                </div>
            </div>

            {/* Policy Table */}
            <table className="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Package Name</th>
                        <th>Policy Status</th>
                        <th>Reported At</th>
                        <th>Customer Name</th>
                        <th>Officer Name</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>
                    {
                    filteredPolicies.length > 0 ? (filteredPolicies.map((p, index) => (
                            <tr key={p.id}>
                                <td>
                                    {(index + 1) +Currentpage * size}
                                </td>
                                <td>{p.packageName}</td>
                                <td>{p.policyStatus}</td>
                                <td>{p.startDate?.toString().split("T")[0]}</td>
                                <td>{p.Customername }</td>
                                <td>{p.Officername}</td>
                                <td>
                                    <button className="btn btn-link p-0 text-danger"
                                        onClick={() =>onDelete(p.id)}>
                                        <i className="bi bi-trash"></i>
                                    </button>
                                </td>
                            </tr>
                        ))) : (
                        <tr>
                            <td colSpan="7" className="text-center">
                                No Policies Found
                            </td>
                        </tr>
                    )}
                </tbody>
            </table>

            {/* Pagination */}
            <nav>
                <ul className="pagination justify-content-center">
                    <li className="page-item">
                        <button className="page-link"
                            disabled={Currentpage === 0}
                            onClick={() =>setCurrentPage(Currentpage - 1)}>
                            Previous
                        </button>
                    </li>
                    {arry.map((_, index) => (
                        <li key={index}className={`page-item ${
                                Currentpage === index
                                    ? "active"
                                    : ""}`}>
                            <button className="page-link"
                                onClick={() =>setCurrentPage(index)}>
                                {index + 1}
                            </button>
                        </li>
                    ))}

                    <li className="page-item">
                        <button className="page-link"
                            disabled={
                                Currentpage === totalpages - 1
                            }
                            onClick={() =>setCurrentPage(Currentpage + 1)}>
                            Next
                        </button>
                    </li>
                </ul>
            </nav>
        </div>
        </>
    );
};

export default AllPolicy;