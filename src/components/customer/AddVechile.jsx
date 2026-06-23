import axios from "axios"
import { useState } from "react"

const AddVehicle = () => {

    const [vehiclemodel, setVehicleModel] = useState("")
    const [vehiclenumber, setVehicleNumber] = useState("")
    const [vehicleColor, setVehicleColor] = useState("")
    const [vehicleType, setVehicleType] = useState("")
    const [successmsg, setSuccessmsg] = useState("")
    const [errmsg, setErrmsg] = useState("")

    const addApi = "http://localhost:8080/api/vehicle/add"

    const add = async (e) => {
        e.preventDefault()

        const body = {
            model: vehiclemodel,
            vehicleColor: vehicleColor,
            vehicleNumber: vehiclenumber,
            vehicleType: vehicleType
        }

        const userconfig = {
            headers: {
                Authorization: "Bearer " + localStorage.getItem("token")
            }
        }

        try {
            await axios.post(addApi, body, userconfig)

            setSuccessmsg("Vehicle Added Successfully")
            setErrmsg("")
            setVehicleModel("")
            setVehicleNumber("")
            setVehicleColor("")
            setVehicleType("")
        }
        catch (err) {
            setErrmsg("Vehicle Addition Failed")
            setSuccessmsg("")
        }
    }

    return (
        <div className="vehicle-bg">
            <div className="overlay"></div>

            <div className="container d-flex justify-content-center align-items-center vh-100">

                <div className="col-lg-5 col-md-7">

                    <div className="card shadow-lg">

                        <div className="card-header">
                            Vehicle Details
                        </div>
                        <div className="card-body">
                            <form onSubmit={add}>

                                {successmsg && (
                                    <div className="alert alert-success">
                                        {successmsg}
                                    </div>
                                )}

                                {errmsg && (
                                    <div className="alert alert-danger">
                                        {errmsg}
                                    </div>
                                )}

                                <input
                                    className="form-control mb-3"
                                    placeholder="Vehicle Model"
                                    
                                    onChange={(e) => setVehicleModel(e.target.value)}
                                />

                                <input className="form-control mb-3"
                                    placeholder="Vehicle Number"
                                    onChange={(e) => setVehicleNumber(e.target.value)}/>

                                <input className="form-control mb-3" placeholder="Vehicle Color"
                                    onChange={(e) => setVehicleColor(e.target.value)}/>
                                <select className="form-select mb-3"
                                    onChange={(e) => setVehicleType(e.target.value)}>
                                    <option value="">Select Vehicle Type</option>
                                    <option value="CAR">CAR</option>
                                    <option value="BIKE">BIKE</option>
                                    <option value="TRUCK">TRUCK</option>
                                    <option value="CAMPER_VAN">CAMPER_VAN</option>
                                </select>
                                <button className="btn btn-primary w-100">
                                    Submit
                                </button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    )
}

export default AddVehicle