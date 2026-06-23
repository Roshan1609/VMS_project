import { useLocation } from "react-router-dom";

const PaymentSuccess = () => {

    const location = useLocation();
    const proposalId = location.state?.proposalId;

    return (
        <div className="success-container">
            <div className="card shadow success-card">
                <div className="checkmark">
                    ✓
                </div>

                <h2 className="text-success">
                    Payment Successful!
                </h2>
                <p className="text-muted">
                    Your transaction has been completed successfully.
                </p>
                <p>
                    <strong>Proposal ID:</strong> {proposalId}
                </p>

                <button
                    className="btn btn-primary mt-3"
                    onClick={() => window.location.href = "/payment"}>
                    Back to Payments
                </button>

            </div>

        </div>
    );
};

export default PaymentSuccess;