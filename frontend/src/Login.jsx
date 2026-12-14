
import React, { useState } from "react";
import "./Login.css";

export default function Login() {

    const [formData, setFormData] = useState({
        email: "",
        password: ""
    });

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };


    const handleSubmit = async (e) => {
    e.preventDefault();


    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailPattern.test(formData.email.trim())) 
    {
        alert("Please enter a valid email address");
        return;
    }

    try {
        const response = await fetch(
            "http://localhost:8081/api/auth/login",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    email: formData.email.trim(),
                    password:formData.password.trim()
                })
            }
        );

        const result = await response.json();

        if (!response.ok) {
            throw new Error(
                result.message || "Login failed"
            );
        }

        alert("Login Successful!");

        setFormData({
            email: "",
            password: "",
        });

    } catch (error) {
        console.error("Login Error:", error);
        alert(error.message);
    }
};

    return (
        <div className="login-container">

            <div className="login-box">

                <h2>Welcome Back!</h2>

                <p>Login to your SigmaGPT account</p>

                <form onSubmit={handleSubmit}>

                    <div className="login-form-group">
                        <label>Email Address</label>

                        <input
                            type="email"
                            name="email"
                            placeholder="Enter your email"
                            value={formData.email}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="login-form-group">
                        <label>Password</label>

                        <input
                            type="password"
                            name="password"
                            placeholder="Enter your password"
                            value={formData.password}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <button type="submit">
                        Login
                    </button>

                    {/* <p >
                        <Link to="/chat"> Login</Link>
                    </p> */}

                </form>

                <p className="register-link">
                    Don't have an account?
                    <Link to="/register"> register</Link>
                </p>

            </div>

        </div>
    );
}
