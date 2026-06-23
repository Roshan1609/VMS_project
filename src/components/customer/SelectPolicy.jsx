import React, { useEffect, useState } from "react";
import { Container, Row, Col, Card, Button } from "react-bootstrap";
import axios from "axios";
import { useNavigate } from "react-router-dom";

const SelectPolicy = () => {

    const navigate = useNavigate();

    const [policies, setPolicies] = useState([]);
    const [selectedPolicy, setSelectedPolicy] = useState(null);

    const policyApi = "http://localhost:8080/api/policy/packages";

    useEffect(() => {
        const fetchPolicies = async () => {
            try {
                const config = {
                    headers: {
                        Authorization:
                            "Bearer " + localStorage.getItem("token")
                    }
                };

                const response = await axios.get(policyApi, config);
                console.log(response.data);
                setPolicies(response.data);

            } catch (err) {
                console.error("Error fetching policies", err);
            }
        };

        fetchPolicies();
    }, []);

    const selectPlan = (policyId) => {
        navigate(`/apply-policy/${policyId}`);
    };

    return (
        <div className="policy-wrapper">

            <Container className="py-5">

                <h1 className="text-center fw-bold text-white mb-2">
                    Choose Your Insurance Plan
                </h1>

                <p className="text-center text-light mb-5">
                    Secure your vehicle with the best protection
                </p>

                <Row>
                    {policies.map((p, index) => (
                        <Col md={4} key={index} className="mb-4">
                            <Card className="policy-card text-center h-100 border-0">
                                <Card.Body>
                                    <div className="icon-box mb-3">
                                        <i className="bi bi-shield-check"></i>
                                    </div>
                                    <h5 className="fw-bold">
                                        {p.id}
                                    </h5>
                                    <p className="text-muted">
                                        {p.packageName}
                                    </p>
                                    <h3 className="fw-bold my-4">
                                        ₹ {p.premiumAmount}
                                        <span className="fs-6 text-muted">
                                            / year
                                        </span>
                                    </h3>
                                    <Button
                                        variant="outline-primary"
                                        className="w-100"
                                        onClick={() => setSelectedPolicy(p)}>
                                        View Details
                                    </Button>

                                    <Button
                                        variant="primary"
                                        className="w-100 mt-2"
                                        onClick={() => selectPlan(p.id)}>
                                        Apply Policy
                                    </Button>

                                </Card.Body>

                            </Card>

                        </Col>
                    ))}

                </Row>

            </Container>
            {
            selectedPolicy && (
                <div
                    className="modal fade show"
                    style={{
                        display: "block",
                        backgroundColor: "rgba(0,0,0,0.6)"
                    }}>
                    <div className="modal-dialog modal-dialog-centered">
                        <div className="modal-content">

                            <div className="modal-header">

                                <h5 className="modal-title">
                                    {selectedPolicy.packageName} Plan Details
                                </h5>

                                <button type="button" className="btn-close"
                                    onClick={() =>setSelectedPolicy(null)}
                                ></button>

                            </div>

                            <div className="modal-body">

                                <h3 className="text-primary mb-3">
                                    ₹ {selectedPolicy.premiumAmount}/year
                                </h3>

                                {selectedPolicy.packageName === "BASIC" && (
                                    <>
                                        <p className="fw-semibold">
                                            Essential protection for budget-conscious drivers.
                                        </p>

                                        <ul>
                                            <li>Third-party liability coverage</li>
                                            <li>Accidental damage protection</li>
                                            <li>24/7 roadside assistance</li>
                                            <li>Quick claim processing</li>
                                        </ul>
                                    </>
                                )}

                                {
                                selectedPolicy.packageName === "STANDARD" && (
                                    <>
                                        <p className="fw-semibold">
                                            Balanced coverage with enhanced vehicle protection.
                                        </p>
                                        <ul>
                                            <li>Everything in Basic Plan</li>
                                            <li>Theft protection</li>
                                            <li>Natural disaster coverage</li>
                                            <li>Cashless garage support</li>
                                            <li>Priority customer support</li>
                                        </ul>
                                    </>
                                )}

                                {selectedPolicy.packageName === "PREMIUM" && (
                                    <>
                                        <p className="fw-semibold">
                                            Complete protection with premium benefits.
                                        </p>
                                        <ul>
                                            <li>Everything in Standard Plan</li>
                                            <li>Zero depreciation cover</li>
                                            <li>Engine protection</li>
                                            <li>Premium roadside assistance</li>
                                            <li>Priority claim settlement</li>
                                            <li>Personal accident cover</li>
                                        </ul>
                                    </>
                                )}

                            </div>
                            <div className="modal-footer">
                                <button
                                    className="btn btn-secondary"
                                    onClick={() =>setSelectedPolicy(null)}>
                                    Close
                                </button>
                                <button className="btn btn-primary"
                                    onClick={() =>selectPlan(selectedPolicy.id)}>
                                    Apply Policy
                                </button>
                            </div>

                        </div>
                    </div>
                </div>
            )}

        </div>
    );
};

export default SelectPolicy;