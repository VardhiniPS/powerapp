import Navbar from "../components/Navbar";
import Sidebar from "../components/Sidebar";

import "../styles/dashboard.css";


function DashboardLayout({ children }) {
	return (
		<div className="dashboard-wrapper">
			<Navbar />
			<div className="dashboard-body">
				<Sidebar />
				<main className="content-area">
					{children}
				</main>
			</div>
		</div>
	);
}

export default DashboardLayout;