// import React from 'react';
// import "../Auth/Login.css";
// import { useNavigate } from 'react-router-dom';
// import "../Auth/Signup.css";


// const Signup = () => {
//     const navigate = useNavigate();

//   return (
//     // <div>Signup</div>

//     <>
//     {/* <div>Login</div> */}
//     <div className='w-100 h-[100vh] flex justify-center border-2 border-red-800 items-center' >
//     <section className="h-[60vh] gradient-custom rounded-md sec">
//   <div className="container py-5 h-100 ">
//     <div className="row d-flex justify-content-center align-items-center h-100">
//       <div className="col-12 col-md-8 col-lg-6 col-xl-5">
//         <div className="card bg-dark text-white rounded-[1rem]" >
//           <div className="card-body p-5 text-center">

//             <div className="mb-md-5 mt-md-4 pb-5">

//               <h2 className="fw-bold mb-2 text-uppercase log-head">Register</h2>
//               <p className="text-white-50 mb-5">Please enter your credentials</p>


//               <div data-mdb-input-init className="form-outline form-white mb-4 flex gap-5">
//                 <label className="form-label" htmlFor="typeEmailX">UserName</label>
//                 <input type="text" id="typeEmailXo" className="form-control form-control-lg p-1 text-black" placeholder='Enter your name' />
//               </div>


//               <div data-mdb-input-init className="form-outline form-white mb-4 flex gap-[3.5rem]">
//                 <label className="form-label" htmlFor="typeEmailX">Email</label>
//                 <input type="email" id="typeEmailX" className="form-control form-control-lg p-1 text-black" placeholder='Enter your email' />
//               </div>

//               <div data-mdb-input-init className="form-outline form-white mb-4 flex gap-[1.5rem]">
//                 <label className="form-label" htmlFor="typePasswordX">Password</label>
//                 <input type="password" id="typePasswordX" className="form-control form-control-lg p-1 text-black" placeholder='Enter your password'/>
//               </div>

//               {/* <p className="small mb-5 pb-lg-2"><a className="text-white-50" href="#!">Forgot password?</a></p> */}

//               <button data-mdb-button-init data-mdb-ripple-init className="btn btn-outline-light btn-lg px-5 hover:text-red-300" type="submit">Signup</button>

//               {/* <div className="d-flex justify-content-center text-center mt-4 pt-1"> */}
//                 {/* <a href="#!" className="text-white"><i className="fab fa-facebook-f fa-lg"></i></a> */}
//                 {/* <a href="#!" className="text-white"><i className="fab fa-twitter fa-lg mx-4 px-2"></i></a> */}
//                 {/* <a href="#!" className="text-white"><i className="fab fa-google fa-lg"></i></a> */}
//               {/* </div> */}

//             </div>

//             <div>
//               <p className="mb-0">Already have a account? <a href="#!" className="text-white-50 fw-bold hover:text-red-200" onClick={()=>navigate("/login")}>Login</a>
//               </p>
//             </div>

//           </div>
//         </div>
//       </div>
//     </div>
//   </div>
// </section>
// </div>
//   </>
//   )
// }

// export default Signup














import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { signup, login } from '../../ApiController/api'; // Automatically log in after signup
import "../Auth/Signup.css";

const Signup = () => {
    const navigate = useNavigate();
    const [username, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const handleSignup = async (e) => {
        e.preventDefault();
        try {
            await signup({ username, email, password });
            const response = await login({ email, password }); // Auto-login
            alert("Signup successful! Redirecting...");
            navigate("/"); // Redirect to home page
        } catch (err) {
            setError(err.message || "Signup failed!");
        }
    };

    return (
        <div className='signup-container'>
            <div className="signup-card">
                <h2 className="signup-head">Sign Up</h2>
                <p className="sub-text">Enter your credentials</p>

                {error && <p className="error-text">{error}</p>}

                <form onSubmit={handleSignup}>
                    <div className="input-group">
                        <label>Username</label>
                        <input 
                            type="text" 
                            placeholder="Enter your name" 
                            value={username} 
                            onChange={(e) => setUsername(e.target.value)} 
                            required
                        />
                    </div>

                    <div className="input-group">
                        <label>Email</label>
                        <input 
                            type="email" 
                            placeholder="Enter your email" 
                            value={email} 
                            onChange={(e) => setEmail(e.target.value)} 
                            required
                        />
                    </div>

                    <div className="input-group">
                        <label>Password</label>
                        <input 
                            type="password" 
                            placeholder="Enter your password" 
                            value={password} 
                            onChange={(e) => setPassword(e.target.value)} 
                            required
                        />
                    </div>

                    <button type="submit" className="btn-signup">Sign Up</button>
                </form>

                <p className="redirect-text">
                    Already have an account? <span onClick={() => navigate("/login")}>Login</span>
                </p>
            </div>
        </div>
    );
}

export default Signup;

