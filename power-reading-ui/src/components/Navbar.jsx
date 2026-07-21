import { Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

import "../styles/navbar.css";

function Navbar() {
	const { user, logout } = useAuth();
	return (
		<nav className="main-navbar">
			<div className="navbar-logo">
				⚡ Power Reading System
			</div>
			<div className="navbar-links">
				<Link to="/">
					Home
				</Link>
				<a href="#features">
					Features
				</a>
				<a href="#about">
					About
				</a>
				{
					user ?
						<>
							<Link to="/dashboard">
								Dashboard
							</Link>
							<span className="user-email">
								/*{user.email}*/
								Welcome, {user?.fullName}
							</span>
							<button
								className="logout-btn"
								onClick={logout}
							>
								Logout
							</button>
						</>
						:
						<>
							<Link
								to="/login"
							>
								Login
							</Link>
							<Link
								to="/register"
								className="register-btn"
							>
								Register
							</Link>
						</>
				}
			</div>
		</nav>
	)
}

export default Navbar;