import axios from "axios"
import { use, useState } from "react"

const AddUser = () => {
    const [name, setName] = useState()
    const [phone, setPhone] = useState()
    const [email, setEmail] = useState()
    const [companyName, setCompanyName] = useState()
    const [successmsg, setSuccessmsg] = useState()
    const [errmsg, seterrmsg] = useState()

    const postApi = "https://jsonplaceholder.typicode.com/users"

    const add = async (e) => {
        e.preventDefault()
        const body = {
            "Name": name,
            "Phone": phone,
            "Email": email,
            "CompanyName": companyName
        }
        try {
            const response = await axios.post(postApi, body)
            console.log(response.data)
            setName('')
            setPhone('')
            setEmail('')
            setCompanyName('')
            setSuccessmsg("User Added Successfully")
            seterrmsg(undefined)
        }
        catch (err) {
            seterrmsg("User Onboarding Failed")
            setSuccessmsg(undefined)
        }
    }
    return (
        <div className="container">
            <div className="row mt-4">
                <div className="col-sm-3"></div>
                <div className="col-md-6">
                    <div className="card">
                        <div className="card-header">
                            User Onboard
                        </div>
                        <div className="card-body">
                            <form onSubmit={(e) => add(e)}>
                                {
                                    successmsg !== undefined ?
                                        <div className="alert alert-primary mt-4">{successmsg}</div> : ""
                                }
                                {
                                    errmsg !== undefined ?
                                        <div className="alert alert-danger mt-4">{errmsg}</div> : ""
                                }
                                <div className="mt-4">
                                    <label>Name</label>
                                    <input type="text" className="form-control" required 
                                    onChange={(e)=>setName(e.target.value)}
                                    value={name}></input>
                                </div>
                                <div className="mt-4">
                                    <label>Phone</label>
                                    <input type="text" className="form-control" required 
                                    onChange={(e)=>setPhone(e.target.value)}
                                    value={phone}></input>
                                </div>
                                <div className="mt-4">
                                    <label>Email</label>
                                    <input type="text" className="form-control" required 
                                    onChange={(e)=>setEmail(e.target.value)}
                                    value={email}></input>
                                </div>
                                <div className="mt-4">
                                    <label>Company Name</label>
                                    <input type="text" className="form-control" required  
                                    onChange={(e)=>setCompanyName(e.target.value)}
                                    value={companyName}></input>
                                </div>
                                <div className="mt-4">
                                    <input type="Submit" className=" btn btn-secondary" value="Add User"></input>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
                <div className="col-sm-3"></div>
            </div>
        </div>
    )
}
export default AddUser