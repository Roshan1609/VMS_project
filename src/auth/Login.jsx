import axios from "axios"
import { useState } from "react"
import { useNavigate } from "react-router-dom"

const Login = () => {
    const [username, setusername] = useState()
    const [password, setpassword] = useState()
    const [errmsg, seterrmsg] = useState()

    const loginApi = "http://localhost:8080/api/auth/login"
    const userdetailsApi="http://localhost:8080/api/auth/get-details"
    const navigate=useNavigate()

    const onLogin = async(e) => {
        e.preventDefault()

        const config = {
            headers: {
                'Authorization': "Basic " + window.btoa(username + ":" + password)
            }
        }
        try {
            const reponse = await axios.get(loginApi,config)
            console.log(reponse.data)
            const token=reponse.data.token
            localStorage.setItem("token",token)
            localStorage.setItem("username",username)

            const userconfig={
                headers :{
                    'Authorization': "Bearer "+ token
                }
            }
            const resp=await axios.get(userdetailsApi,userconfig)
            console.log(resp.data)
            const role=resp.data.role

            switch(role)
            {
                case 'CUSTOMER':
                    navigate('/customer')
                    break;
                case 'OFFICER':
                    navigate('/officer')
                    break; 
                case 'ADMIN':
                    navigate('/admin')
                    break;       
            }
        }
        catch (errmsg) {
            seterrmsg("Invalid Credentials")
        }
    }
    return (
  <div className="login-page">
    <div className="container-fluid h-100">
      <div className="row h-100">
        <div className="col-lg-7 login-banner d-none d-lg-flex">
          <div className="banner-content">
            <h1>Drive Protected.</h1>
            <h1>Drive Confident.</h1>

            <p>
              Secure automobile insurance with fast claims,
              nationwide coverage and 24/7 support.
            </p>

            <div className="stats-box">
              <div>
                <h3>50K+</h3>
                <span>Customers</span>
              </div>

              <div>
                <h3>98%</h3>
                <span>Claim Success</span>
              </div>

              <div>
                <h3>24/7</h3>
                <span>Support</span>
              </div>
            </div>
          </div>
        </div>

        
        <div className="col-lg-5 d-flex align-items-center justify-content-center">
          <div className="login-card">
            <div className="text-center mb-4">
              <div className="login-logo">🚗</div>
              <h2 className="mt-3">Welcome Back</h2>

              <p className="text-muted">
                Sign in to your AutoZen account
              </p>
            </div>
            <form onSubmit={onLogin}>
              {errmsg && (
                <div className="alert alert-danger">
                  {errmsg}
                </div>
              )}
              <div className="mb-4">
                <label className="form-label">
                  Username
                </label>
                <input type="text" className="form-control form-control-lg"
                  onChange={(e) => setusername(e.target.value)}/>
              </div>
              <div className="mb-4">
                <label className="form-label">
                  Password
                </label>
                <input
                  type="password"
                  className="form-control form-control-lg"
                  onChange={(e) => setpassword(e.target.value)}/>
              </div>
              <button className="btn login-submit-btn w-100"
                type="submit">
                Login
              </button>

            </form>
          </div>
        </div>
      </div>
    </div>

  </div>
);
}
export default Login