import { Route, Routes } from "react-router-dom"
import Home from "./pages/Home"
import Auth from "./pages/Auth"
import PageNotFound from "./pages/PageNotFound"
import CustomerDashboard from "./pages/CustomerDashboard"
import OfficerDashboard from "./pages/OfficerDashboard"
import AdminDashboard from "./pages/AdminDashboard"
import CustomerPolicyList from "./components/customer/CustomerPolicyList"
import AddVehicle from "./components/customer/AddVechile"
import ViewPolicy from "./components/customer/ViewPolicy"
import RaiseClaim from "./components/customer/RaiseClaim"
import TrackClaim from "./components/customer/TrackClaim"
import SelectPolicy from "./components/customer/SelectPolicy"
import ApplyPolicy from "./components/customer/ApplyPolicy"
import ReviewPolicy from "./components/officer/ReviewPolicy"
import ReviewClaim from "./components/officer/ReviewClaim"
import PolicyList from "./components/officer/PolicyList"
import OfficerOnboard from "./components/officer/OfficerOnboard"
import AllPolicy from "./components/admin/AllPolicyList"
import CustomerOnboard from "./components/customer/CustomerOnboard"
import Payment from "./components/customer/Payment"
import PaymentSuccess from "./components/customer/PaymentSuccess"

const App = () => {
  return (
    <div>
      <Routes>
        <Route path="/" element={<Home />}></Route>
        <Route path="/login" element={<Auth />}></Route>
        <Route path="/customer" element={<CustomerDashboard />}></Route>
        <Route path="/customer-signup" element={<CustomerOnboard/>}></Route>
        <Route path="/officer" element={<OfficerDashboard />}></Route>
        <Route path="/admin" element={<AdminDashboard />}></Route>
        <Route path="*" element={<PageNotFound />}></Route>
        <Route path="/customerlist" element={<CustomerPolicyList />}></Route>
        <Route path="/addvehicle" element={<AddVehicle />}></Route>
        <Route path="/viewPolicy" element={<ViewPolicy />}></Route>
        <Route path="/raiseClaim" element={<RaiseClaim />}></Route>
        <Route path="/trackclaim" element={<TrackClaim />}></Route>
        <Route path="/selectpolicy" element={<SelectPolicy/>}></Route>
        <Route path="/apply-policy/:policyId" element={<ApplyPolicy/>}></Route>
        <Route path="/review-policy" element={<ReviewPolicy/>}></Route>
        <Route path="/review-claim" element={<ReviewClaim/>}></Route>
        <Route path="/policy-list" element={<PolicyList/>}></Route>
        <Route path="/officerOn" element={<OfficerOnboard/>}></Route>
        <Route path="/allpolicy" element={<AllPolicy/>}></Route>
        <Route path="/payment" element={<Payment/>}></Route>
        <Route path="/payment-success" element={<PaymentSuccess/>}></Route>
      </Routes>
    </div>
  )
}
export default App