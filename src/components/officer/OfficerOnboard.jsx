import axios from "axios";
import { useState } from "react";
import NavbarAdmin from "../Navbar-Admin";

const OfficerOnboard = () => {

    const [name, setname] = useState();
    const [username, setusername] = useState();
    const [designation, setdesignation] = useState();

    const postApi = "http://localhost:8080/api/officer/add";

    const [errmsg, seterrmsg] = useState();
    const [Successmsg, setSuccessmsg] = useState();
    const [errNamemsg, seterrNamemsg] = useState();
    const [errUsernamemsg, seterrUsernamemsg] = useState();
    const [errdesing, seterrdesign] = useState();

    const onSignup = async (e) => {

        e.preventDefault();

        const body = {
            name: name,
            username: username,
            designation: designation
        };
        const userconfig = {
            headers: {
                Authorization:"Bearer " +localStorage.getItem("token")
            }
        };
        try {
            await axios.post(postApi,body,userconfig);
            setSuccessmsg("Officer Onboarded");
            setname("");
            setusername("");
            setdesignation("");
            seterrmsg(undefined);
            seterrNamemsg(undefined);
            seterrUsernamemsg(undefined);
            seterrdesign(undefined);

        }
        catch (err) {
            console.log(err);
            seterrmsg("Onboarding Failed " +(err.response?.data?.message || ""));
            seterrNamemsg(err.response?.data?.name ||undefined);
            seterrUsernamemsg(err.response?.data?.username ||undefined);
            seterrdesign(err.response?.data?.designation ||undefined);
            setSuccessmsg(undefined);
        }
    };

    return (
        <>
            <NavbarAdmin />
            <div className="officer-onboard-page">

                <div className="officer-page-title">

                    <h1>Officer Management Portal</h1>

                    <p>
                        Register and onboard officers into the system
                    </p>

                </div>

                <div className="container">

                    <div className="row justify-content-center">

                        <div className="col-lg-8">

                            <div className="card">

                                <div className="card-header">
                                    Officer Onboarding
                                </div>

                                <div className="card-body">

                                    <form onSubmit={(e) =>onSignup(e)}>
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
                                                            color: "red",
                                                            fontSize: "11px"
                                                        }}
                                                    >
                                                        {errNamemsg}
                                                    </span>
                                                    : ""
                                            }
                                            <label>Name</label>
                                            <input type="text" className="form-control" required
                                                onChange={(e) =>setname(e.target.value)}
                                            />
                                        </div>
                                        <div className="mb-4">
                                            {
                                                errUsernamemsg !== undefined ?
                                                    <span
                                                        style={{
                                                            color: "red",
                                                            fontSize: "11px"
                                                        }}
                                                    >
                                                        {errUsernamemsg}
                                                    </span>
                                                    : ""
                                            }
                                            <label>Username</label>
                                            <input type="text" className="form-control" required
                                                onChange={(e) => setusername(e.target.value)}
                                            />
                                        </div>
                                        <div className="mb-4">
                                            {
                                                errdesing !== undefined ?
                                                    <span
                                                        style={{
                                                            color: "red",
                                                            fontSize: "11px"
                                                        }}
                                                    >
                                                        {errdesing}
                                                    </span>

                                                    : ""
                                            }
                                            <label>Designation</label>
                                            <input type="text" className="form-control" required
                                                onChange={(e) =>setdesignation(e.target.value)}
                                            />

                                        </div>
                                        <div className="mb-4">
                                            <input type="submit" className="btn btn-secondary" value="Add Officer"/>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </>
    );
};

export default OfficerOnboard;