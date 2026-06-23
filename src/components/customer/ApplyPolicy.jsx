import axios from "axios";
import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";

const ApplyPolicy = () => {

    const { policyId } = useParams();

    const [vehicles, setVehicles] = useState([]);
    const [vehicleId, setVehicleId] = useState("");
    const [addons, setAddons] = useState([]);
    const [selectedAddons, setSelectedAddons] = useState([]);
    const [quote, setQuote] = useState(null);

    const getApi = "http://localhost:8080/api/vehicle/all";
    const addonApi = "http://localhost:8080/api/addon/all";
    const quoteApi = "http://localhost:8080/api/proposal/quote";
    const postApi = "http://localhost:8080/api/proposal/add";

    useEffect(() => {
        console.log("useEffect started");
        const fetchData = async () => {
            try {
                const config = {
                    headers: {
                        Authorization: "Bearer " + localStorage.getItem("token")
                    }
                };
                
                const vehicleResponse = await axios.get(getApi, config);
                setVehicles(vehicleResponse.data);

                const addonResponse = await axios.get(addonApi);
                console.log(addonResponse.data)
                setAddons(addonResponse.data);

            } catch (err) {
                console.error("API Error:", err);
            }
        };
        fetchData();
    }, []);

    const generateQuote = async () => {
        const config = {
            headers: {
                Authorization: "Bearer " + localStorage.getItem("token")
            }
        };

        const body = {
            vehicleId,
            policyId,
            addonIds: selectedAddons
        };

        try {
            const response = await axios.post(quoteApi, body, config);
            console.log(response.data)
            setQuote(response.data);
        } 
        catch (err) {
            console.log(err);
            alert("Quote generation failed");
        }
    };

    const submitProposal = async () => {
        const config = {
            headers: {
                Authorization: "Bearer " + localStorage.getItem("token")
            }
        };
        const body = {
            vehicleId,
            policyId,
            addonIds: selectedAddons
        };

        console.log("vehicleId", vehicleId);
        console.log("policyId", policyId);
        console.log("addonIds", selectedAddons);

        try {
            await axios.post(postApi, body, config);
            alert("Proposal Submitted Successfully");
        }
        catch (err) {
            console.error(err);
            alert("Proposal Failed");
        }
    };

    return (
        <div className="container mt-5 apply-policy-page">
            <h2>Select Vehicle</h2>
            <select
                className="form-select"
                value={vehicleId}
                onChange={(e) => setVehicleId(e.target.value)}>
                <option value="">Select Vehicle</option>
                {
                vehicles.map((v) => (
                    <option key={v.id} value={v.id}>
                        {v.model} - {v.vehicleNumber}
                    </option>
                ))}
            </select>

            <h4 className="mt-4">Select Addons</h4>
            {addons.map((a) => (
                <div key={a.id} className="form-check">
                    <input
                        className="form-check-input"
                        type="checkbox"
                        value={a.id}
                        onChange={(e) => {
                            if (e.target.checked) {
                                setSelectedAddons([...selectedAddons, a.id]);
                            } else {
                                setSelectedAddons(
                                    selectedAddons.filter(id => id !== a.id)
                                );
                            }
                        }}/>
                    <label className="form-check-label">
                        {a.addon_name} ₹{a.addon_price}
                    </label>
                </div>
            ))}

            <button
                className="btn btn-warning mt-3 me-2"
                onClick={generateQuote}>
                Generate Quote
            </button>
            {
            quote && (
                <div className="card mt-4">
                    <div className="card-body">

                        <h4>Quote Summary</h4>

                        <p>Package : {quote.packageName}</p>
                        <p>Base Premium : ₹{quote.premiumAmount}</p>
                        <p>Addon Price : ₹{quote.addonPrice}</p>

                        <h5>Total Premium : ₹{quote.totalPremium}</h5>

                    </div>
                </div>
            )}
            <button
                className="btn btn-primary mt-3"
                onClick={submitProposal}>
                Submit Proposal
            </button>
        </div>
    );
};

export default ApplyPolicy;