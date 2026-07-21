import { Link } from "react-router-dom";

function Sidebar() {
	
	const role = localStorage.getItem("role");
	
	return (
		<div className="sidebar">
			<ul>
				<li>
					<Link to="/dashboard">
						🏠 Dashboard
					</Link>
				</li>
				<li>
					<Link to="/profile">
						👤 Profile
					</Link>
				</li>
				<li>
					<Link to="/meters">
						⚡ My Meters
					</Link>
				</li>
				<li>
				    <Link to="/upload-reading">
				        📷 Upload Reading
				    </Link>
				</li>
				<li>
					<Link to="/readings">
						📊 Readings
					</Link>
				</li>
				<li>
					<Link to="/bills">
						🧾 Bills
					</Link>
				</li>
				
				{
					role === "ADMIN" &&
					<li>
						<a href="/admin/bills">
							Bill Management
						</a>
					</li>
				}
				
				<li>
					<Link to="/payments">
						💳 Payments
					</Link>
				</li>
				<li>
					<Link to="/notifications">
						🔔 Notifications
					</Link>
				</li>
			</ul>
		</div>
	);
}

export default Sidebar;