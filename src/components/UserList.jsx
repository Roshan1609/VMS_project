import axios from "axios"
import { useEffect, useState } from "react"

const UserList = () => {
    const [list, setList] = useState([])
    const getApi = "https://jsonplaceholder.typicode.com/users"
    const deleteApi = "https://jsonplaceholder.typicode.com/users/"

    useEffect(() => {
        const getall = async () => {
            try {
                const response = await axios.get(getApi)
                console.log(response.data)
                setList(response.data)
            }
            catch (err) {
            }
        }
        getall()
    }, [])

    const handleDelete = async (id) => {
        try {
            await axios.delete(deleteApi + `${id}`);
            setList(list.filter((l) => l.id !== id));
            console.log("User deleted from the system");

        } catch (err) {
        }
    };
    return (
        <div className="container">
            <table className="table">
                <thead>
                    <tr>
                        <th scope="col">#</th>
                        <th scope="col">Name</th>
                        <th scope="col">Email</th>
                        <th scope="col">Phone</th>
                        <th scope="col">CompanyName</th>
                        <th scope="col">Action</th>
                    </tr>
                </thead>
                <tbody>
                    {
                        list.map((l, index) => (
                            <tr key={l.id}>
                                <th scope="row">{index + 1}</th>
                                <td>{l.name}</td>
                                <td>{l.email}</td>
                                <td>{l.phone}</td>
                                <td>{l.company?.name}</td>
                                <td>
                                    
                                        <button className="btn btn-danger"
                                            onClick={() => handleDelete(l.id)}>
                                        Delete
                                        </button>

                                </td>
                            </tr>
                        ))
                    }

                </tbody>
            </table>
        </div>
    )
}
export default UserList