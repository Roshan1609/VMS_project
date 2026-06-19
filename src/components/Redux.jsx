import { useEffect, useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import { getAll } from "../store/action/Action";

const Redux = () => {
    const dispatch = useDispatch();

    const [page, setPage] = useState(1);

    const { user, totalPages } = useSelector((state) => state.user);

    useEffect(() => {
        dispatch(getAll(page));
    }, [page]);

    return (
        <div className="container mt-4">
            <h2 className="text-center mb-3">User List</h2>

            <table className="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>Status</th>
                        <th>Species</th>
                        <th>Origin Name</th>
                        <th>Location Name</th>
                    </tr>
                </thead>

                <tbody>
                    {user?.map((u, index) => (
                        <tr key={u.id}>
                            <td>{(page-1)*20+(index + 1)}</td>
                            <td>{u.name}</td>
                            <td>{u.status}</td>
                            <td>{u.species}</td>
                            <td>{u.origin?.name}</td>
                            <td>{u.location?.name}</td>
                        </tr>
                    ))}
                </tbody>
            </table>

            <div className="d-flex justify-content-center mt-3">
                <nav>
                    <div className="d-flex justify-content-center gap-2 mt-4">

                        <button
                            className="btn btn-outline-primary"
                            disabled={page === 1}
                            onClick={() => setPage(page - 1)}
                        >
                            Previous
                        </button>

                        <span className="align-self-center fw-bold">
                            {page}
                        </span>

                        <button
                            className="btn btn-outline-primary"
                            disabled={page === totalPages}
                            onClick={() => setPage(page + 1)}>
                            Next
                        </button>

                    </div>
                </nav>
            </div>
        </div>
    );
};

export default Redux;