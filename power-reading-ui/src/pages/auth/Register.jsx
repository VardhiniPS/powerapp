import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";

import { registerUser } from "../../api/api";

import "../../styles/auth.css";

function Register() {

    const navigate = useNavigate();

    const [loading, setLoading] = useState(false);

    const [error, setError] = useState("");

    const [form, setForm] = useState({

        fullName: "",
        email: "",
        phone: "",
        address: "",
        password: ""

    });

    const handleChange = (e) => {

        setForm({

            ...form,

            [e.target.name]: e.target.value

        });

    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        setError("");

        setLoading(true);

        try {

            await registerUser(form);

            navigate("/login");

        }
		catch (err) {
		    setError(
		        err.response?.data?.message ||
		        "Registration failed."
		    );
		}
        finally {

            setLoading(false);

        }

    };

    return (

        <div className="auth-page">

            <div className="auth-card">

                <div className="auth-logo">
                    ⚡
                </div>

                <h1 className="auth-title">
                    Power Reading System
                </h1>

                <h2>Create Account</h2>

                <p className="auth-subtitle">
                    Join Power Reading System
                </p>

                {error &&
                    <div className="error-message">
                        {error}
                    </div>
                }

                <form onSubmit={handleSubmit}>

                    <div className="form-group">
                        <label>Full Name</label>
                        <input
                            name="fullName"
                            value={form.fullName}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="form-group">
                        <label>Email</label>
                        <input
                            type="email"
                            name="email"
                            value={form.email}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <div className="form-group">
                        <label>Phone</label>
                        <input
                            name="phone"
                            value={form.phone}
                            onChange={handleChange}
                        />
                    </div>

                    <div className="form-group">
                        <label>Address</label>
                        <input
                            name="address"
                            value={form.address}
                            onChange={handleChange}
                        />
                    </div>

                    <div className="form-group">
                        <label>Password</label>
                        <input
                            type="password"
                            name="password"
                            value={form.password}
                            onChange={handleChange}
                            required
                        />
                    </div>

                    <button
                        className="auth-btn"
                        disabled={loading}
                    >
                        {loading ? "Creating..." : "Register"}
                    </button>

                </form>

                <p className="auth-footer">

                    Already have an account?

                    <Link to="/login">
                        Login
                    </Link>

                </p>

            </div>

        </div>

    );

}

export default Register;