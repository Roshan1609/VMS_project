import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";


const Home = () => {
  const navigate = useNavigate()
  const Login = () => {
    navigate('/login')
  }
  return (
    <>
      <Navbar />
      <div id="heroCarousel" className="carousel slide" data-bs-ride="carousel">
        <div className="carousel-inner">
          <div className="carousel-item active">
            <img src="https://images.pexels.com/photos/3802510/pexels-photo-3802510.jpeg"
              className="d-block w-100 hero-img"
              alt="car" />
            <div className="carousel-caption">
              <h1>Drive Protected. Drive Confident.</h1>
              <p>
                Comprehensive automobile insurance tailored for every journey.
              </p>
              <button className="btn btn-secondary btn-lg" onClick={() => Login()}>
                Get Insured Today
              </button>
            </div>
          </div>

          <div className="carousel-item">
            <img src="https://images.pexels.com/photos/170811/pexels-photo-170811.jpeg"
              className="d-block w-100 hero-img"
              alt="car" />
            <div className="carousel-caption">
              <h1>Fast Claims. Zero Hassle.</h1>
              <p>Experience seamless claim settlements.</p>
            </div>
          </div>

          <div className="carousel-item">
            <img src="https://images.pexels.com/photos/358070/pexels-photo-358070.jpeg"
              className="d-block w-100 hero-img"
              alt="car"
            />
            <div className="carousel-caption">
              <h1>Protection That Moves With You</h1>
              <p>Premium coverage for modern drivers.</p>
            </div>
          </div>
        </div>

        <button className="carousel-control-prev"
          type="button"
          data-bs-target="#heroCarousel"
          data-bs-slide="prev">
          <span className="carousel-control-prev-icon"></span>
        </button>

        <button className="carousel-control-next"
          type="button"
          data-bs-target="#heroCarousel"
          data-bs-slide="next">
          <span className="carousel-control-next-icon"></span>
        </button>
      </div>
      <section className="container py-5">
        <h2 className="section-title text-center">
          Why Choose Auto Zen?
        </h2>

        <div className="row text-center">
          <div className="col-md-4">
            <div className="feature-box">
              <h4>24/7 Support</h4>
              <p>Dedicated support whenever you need assistance.</p>
            </div>
          </div>

          <div className="col-md-4">
            <div className="feature-box">
              <h4>Fast Claims</h4>
              <p>Quick and transparent claim settlement process.</p>
            </div>
          </div>

          <div className="col-md-4">
            <div className="feature-box">
              <h4>Nationwide Coverage</h4>
              <p>Protection across the country with trusted partners.</p>
            </div>
          </div>
        </div>
      </section>


      <section className="policy-section py-5">
        <div className="container">
          <h2 className="section-title text-center">
            Insurance Plans
          </h2>

          <div className="row g-4">


            <div className="col-md-4">
              <div className="flip-card">
                <div className="flip-card-inner">

                  <div className="flip-card-front basic">
                    <h3>BASIC</h3>
                    <h1>₹5,000</h1>
                  </div>

                  <div className="flip-card-back">
                    <h4>Basic Plan</h4>
                    <ul>
                      <li>Third-party coverage</li>
                      <li>Accidental damage</li>
                      <li>Roadside assistance</li>
                    </ul>
                  </div>

                </div>
              </div>
            </div>


            <div className="col-md-4">
              <div className="flip-card">
                <div className="flip-card-inner">

                  <div className="flip-card-front standard">
                    <h3>STANDARD</h3>
                    <h1>₹7,500</h1>
                  </div>

                  <div className="flip-card-back">
                    <h4>Standard Plan</h4>
                    <ul>
                      <li>Everything in Basic</li>
                      <li>Theft protection</li>
                      <li>Natural disaster cover</li>
                      <li>Cashless garage network</li>
                    </ul>
                  </div>

                </div>
              </div>
            </div>


            <div className="col-md-4">
              <div className="flip-card">
                <div className="flip-card-inner">

                  <div className="flip-card-front premium">
                    <h3>PREMIUM</h3>
                    <h1>₹10,000</h1>
                  </div>

                  <div className="flip-card-back">
                    <h4>Premium Plan</h4>
                    <ul>
                      <li>Everything in Standard</li>
                      <li>Zero depreciation</li>
                      <li>Engine protection</li>
                      <li>Priority claim processing</li>
                    </ul>
                  </div>

                </div>
              </div>
            </div>

          </div>
        </div>
      </section>

      <section className="container py-5">
        <div className="row text-center">

          <div className="col-md-3">
            <h1>400K+</h1>
            <p>Customers</p>
          </div>

          <div className="col-md-3">
            <h1>98%</h1>
            <p>Claim Success</p>
          </div>

          <div className="col-md-3">
            <h1>24/7</h1>
            <p>Support</p>
          </div>

          <div className="col-md-3">
            <h1>100+</h1>
            <p>Partner Garages</p>
          </div>

        </div>
      </section>


      <footer className="footer">
        <div className="container">
          <div className="row">

            <div className="col-md-4">
              <h3>Auto Zen</h3>
              <p>
                Secure, reliable, and affordable automobile
                insurance solutions.
              </p>
            </div>

            <div className="col-md-4">
              <h5>Quick Links</h5>
              <ul className="list-unstyled">
                <li>Home</li>
                <li>Policies</li>
                <li>Claims</li>
                <li>Contact</li>
              </ul>
            </div>

            <div className="col-md-4">
              <h5>Contact</h5>
              <p>support@autozen.com</p>
              <p>+91 98765 43210</p>
            </div>

          </div>

          <hr />

          <p className="text-center mb-0">
            © 2026 Auto Zen Insurance. All Rights Reserved.
          </p>
        </div>
      </footer>
    </>
  );
};

export default Home;