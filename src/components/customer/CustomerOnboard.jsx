
import axios from "axios"
import { useState } from "react"
import NavbarSignup from "../NavBarSignup"

const CustomerOnboard = () => {

    const [name, setname] = useState("")
    const [username, setusername] = useState("")
    const [phone, setphone] = useState("")
    const [address, setAddress] = useState("")
    const [dob, setdob] = useState("")

    const [file, setFile] = useState()

    const postApi = "http://localhost:8080/api/customer/customer-signup"
    const uploadApi = "http://localhost:8080/api/file/officer/upload"

    const [errmsg, seterrmsg] = useState()
    const [Successmsg, setSuccessmsg] = useState()

    const [errNamemsg, seterrNamemsg] = useState()
    const [errUsernamemsg, seterrUsernamemsg] = useState()
    const [errphonemsg, seterrphonemsg] = useState()
    const [erraddressmsg, seterraddressmsg] = useState()
    const [errdobmsg, seterrdobmsg] = useState()

    const [fileErrMsg, setFileErrMsg] = useState()

    const handleFileChange = (e) => {
        setFile(e.target.files[0])
        setFileErrMsg(undefined)
    }

    const onSignup = async (e) => {
        e.preventDefault()

        if (!file) {
            setFileErrMsg("Please upload an ID proof")
            return
        }

        const body = {
            name: name,
            username: username,
            phone: phone,
            address: address,
            dob: dob
        }

        const userconfig = {
            headers: {
                Authorization:
                    "Bearer " + localStorage.getItem("token")
            }
        }

        try {
            await axios.post(postApi,body,userconfig)

            const formData = new FormData()
            formData.append("file", file)
            await axios.post(uploadApi,formData,userconfig)

            setSuccessmsg("Customer Onboarded Successfully")
            setname("")
            setusername("")
            setphone("")
            setAddress("")
            setdob("")
            setFile(undefined)
            seterrmsg(undefined)
            setFileErrMsg(undefined)
            seterrNamemsg(undefined)
            seterrUsernamemsg(undefined)
            seterrphonemsg(undefined)
            seterraddressmsg(undefined)
            seterrdobmsg(undefined)

        }
         catch (err) {
            console.log(err)
            seterrmsg("Onboarding Failed " )
            setSuccessmsg(undefined)
        }
    }

    return (
        <>
        <NavbarSignup/>
        <div className="customer-onboard-page">
        <div className="container">
            <div className="row mt-4">
                <div className="col-lg-12">
                    <div className="card">
                        <div className="card-header">
                            Customer Onboarding
                        </div>
                        <div className="card-body">
                            <form onSubmit={onSignup}>
                                {
                                    Successmsg !== undefined ?
                                        <div className="alert alert-success mb-4">
                                            {Successmsg}
                                        </div>
                                        : ""
                                }

                                {
                                    errmsg !== undefined ?
                                        <div className="alert alert-danger mb-4">
                                            {errmsg}
                                        </div>
                                        : ""
                                }

                                <div className="mb-4">

                                    {
                                        errNamemsg !== undefined ?
                                            <span
                                                style={{
                                                    color: 'red',
                                                    fontSize: '11px'
                                                }}
                                            >
                                                {errNamemsg}
                                            </span>
                                            : ""
                                    }
                                    <label>Name</label>
                                    <input type="text" className="form-control" required
                                        value={name}
                                        onChange={(e) =>
                                            setname(e.target.value)
                                        }
                                    />
                                </div>
                                <div className="mb-4">
                                    {
                                        errUsernamemsg !== undefined ?
                                            <span
                                                style={{
                                                    color: 'red',
                                                    fontSize: '11px'
                                                }}
                                            >
                                                {errUsernamemsg}
                                            </span>
                                            : ""
                                    }
                                    <label>Username</label>
                                    <input type="text" className="form-control" required
                                        value={username}
                                        onChange={(e) =>
                                            setusername(e.target.value)
                                        }
                                    />
                                </div>
                                <div className="mb-4">
                                    {
                                        errphonemsg !== undefined ?
                                            <span
                                                style={{
                                                    color: 'red',
                                                    fontSize: '11px'
                                                }}
                                            >
                                                {errphonemsg}
                                            </span>
                                            : ""
                                    }
                                    <label>Phone Number</label>
                                    <input type="text" className="form-control" required
                                        value={phone}
                                        onChange={(e) =>
                                            setphone(e.target.value)
                                        }/>
                                </div>
                                <div className="mb-4">
                                    {
                                        erraddressmsg !== undefined ?
                                            <span
                                                style={{
                                                    color: 'red',
                                                    fontSize: '11px'
                                                }}
                                            >
                                                {erraddressmsg}
                                            </span>
                                            : ""
                                    }
                                    <label>Address</label>
                                    <input type="text" className="form-control" required
                                        value={address}
                                        onChange={(e) =>
                                            setAddress(e.target.value)
                                        }/>
                                </div>

                                <div className="mb-4">
                                    {
                                        errdobmsg !== undefined ?
                                            <span
                                                style={{
                                                    color: 'red',
                                                    fontSize: '11px'
                                                }}
                                            >
                                                {errdobmsg}
                                            </span>
                                            : ""
                                    }
                                    <label>DOB</label>
                                    <input type="date" className="form-control" required
                                        value={dob}
                                        onChange={(e) =>
                                            setdob(e.target.value)
                                        }
                                    />
                                </div>
                                <div className="mb-4">
                                    {
                                        fileErrMsg !== undefined ?
                                            <span
                                                style={{
                                                    color: 'red',
                                                    fontSize: '11px'
                                                }}
                                            >
                                                {fileErrMsg}
                                            </span>
                                            : ""
                                    }
                                    <label>Upload ID Proof</label>
                                    <input type="file" className="form-control"
                                        onChange={handleFileChange}
                                    />
                                </div>
                                <div className="mb-4">
                                    <input type="submit" className="btn btn-secondary"
                                        value="Sign Up"/>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        </div>
         </>
    )
}

export default CustomerOnboard
