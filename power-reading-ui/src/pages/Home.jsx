import { Link } from "react-router-dom";

import "../styles/home.css";

function Home() {
	return (
		<div className="home">
			<section className="hero">
				<div className="hero-content">
					<h1>
						Smart Electricity Management
					</h1>
					<p>
						Monitor your electricity consumption,
						manage bills and make payments easily.
					</p>
					<div>
						<Link
							to="/login"
							className="home-btn"
						>
							Get Started
						</Link>
					</div>
				</div>
			</section>
			<section id="features" className="features">
				<h2>
					Our Features
				</h2>
				<div className="feature-grid">
					<div className="feature-card">
						<h3>
							⚡ Smart Meter Tracking
						</h3>
						<p>
							Track electricity usage in real time.
						</p>
					</div>
					<div className="feature-card">
						<h3>
							💳 Online Payments
						</h3>
						<p>
							Pay electricity bills securely online.
						</p>
					</div>
					<div className="feature-card">
						<h3>
							📊 Analytics Dashboard
						</h3>
						<p>
							Understand your consumption patterns.
						</p>
					</div>
				</div>
			</section>
			<section id="about" className="about">
				<h2>
					About Power Reading System
				</h2>
				<p>
					A complete electricity management platform
					for customers and administrators.
				</p>
			</section>
			<footer>
				<p>
					© 2026 Power Reading System.
					All Rights Reserved.
				</p>
			</footer>
		</div>
	)
}

export default Home;