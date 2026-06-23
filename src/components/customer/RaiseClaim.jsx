import axios from "axios"
import { useState } from "react"

const RaiseClaim = () => {

    const [PolicyId, setPolicyId] = useState("")
    const [claimDesc, setClaimDesc] = useState("")
    const [amt, setAmt] = useState("")

    const [file, setFile] = useState()
    const [fileErrMsg, setFileErrMsg] = useState()

    const [successmsg, setSuccessmsg] = useState()
    const [errmsg, setErrmsg] = useState()

    const claimApi = "http://localhost:8080/api/claim/add"
    const claimFileApi = "http://localhost:8080/api/file/claim/upload"

    const handleFileChange = (e) => {
        setFile(e.target.files[0])
        setFileErrMsg(undefined)
    }

    const raiseClaim = async (e) => {
        e.preventDefault()

        if (!file) {
            setFileErrMsg("Please upload a supporting document")
            return
        }

        const body = {
            proposalId: PolicyId,
            claim_desc: claimDesc,
            amount: amt
        }

        const userconfig = {
            headers: {
                Authorization:
                    "Bearer " + localStorage.getItem("token")
            }
        }

        try {
            // Raise Claim
            const response=await axios.post(claimApi, body, userconfig)
            console.log(response.data)
            const claimId = response.data.id
            // Upload File
            const formData = new FormData()
            formData.append("file", file)
            formData.append("claimId", claimId)


            await axios.post(claimFileApi,formData,userconfig)
            setSuccessmsg("Claim Added Successfully")
            setErrmsg(undefined)
            setPolicyId("")
            setClaimDesc("")
            setAmt("")
            setFile(undefined)
            setFileErrMsg(undefined)

        } 
        catch (err) {
            console.log(err)
            setErrmsg("Claim Raise Failed")
            setSuccessmsg(undefined)
        }
    }

    return (
        <div className="min-vh-100 d-flex align-items-center justify-content-center purple-bg">
            <div className="container">
                <div className="row justify-content-center">
                    <div className="col-md-6 col-lg-5">
                        <div className="card border-0 shadow-lg">
                            <div className="card-header text-center text-white fw-bold fs-5 purple-header">
                                Raise Claim
                            </div>
                            <div className="card-body p-4 bg-light">
                                <form onSubmit={raiseClaim}>

                                    {successmsg && (
                                        <div className="alert alert-success py-2">
                                            {successmsg}
                                        </div>
                                    )}

                                    {errmsg && (
                                        <div className="alert alert-danger py-2">
                                            {errmsg}
                                        </div>
                                    )}

                                    <div className="form-floating mb-3">
                                        <input type="number" className="form-control" placeholder="Proposal ID"  required
                                            value={PolicyId}
                                            onChange={(e) =>
                                                setPolicyId(e.target.value)
                                            }/>
                                        <label>Proposal ID</label>
                                    </div>

                                    <div className="form-floating mb-3">
                                        <input type="text" className="form-control" placeholder="Claim Description" required
                                            value={claimDesc}
                                            onChange={(e) =>
                                                setClaimDesc(e.target.value)
                                            }/>
                                        <label>Claim Description</label>
                                    </div>
                                    <div className="form-floating mb-3">
                                        <input type="number" className="form-control" placeholder="Amount" required
                                            value={amt}
                                            onChange={(e) =>
                                                setAmt(e.target.value)
                                            }/>
                                        <label>Amount</label>
                                    </div>
                                    <div className="mb-3">
                                        {
                                        fileErrMsg && (
                                            <div
                                                style={{
                                                    color: "red",
                                                    fontSize: "11px"
                                                }}
                                                className="mb-1">
                                                {fileErrMsg}
                                            </div>
                                        )}

                                        <label className="form-label">
                                            Upload Supporting Document
                                        </label>

                                        <input type="file" className="form-control"
                                            onChange={handleFileChange}
                                            required/>
                                    </div>
                                    <button
                                        type="submit"
                                        className="btn purple-btn w-100 py-2 fw-semibold">
                                        Submit Claim
                                    </button>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    )
}

export default RaiseClaim