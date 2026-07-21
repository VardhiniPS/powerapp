import { useEffect, useState } from "react";
import dashboardService from "../../services/dashboardService";
import ConsumptionChart from "../../components/dashboard/ConsumptionChart";
import BillChart from "../../components/dashboard/BillChart";
import "../../styles/dashboard.css";

import DashboardLayout from "../../layouts/DashboardLayout";

function Dashboard() {
	const [dashboard, setDashboard] = useState(null);
	useEffect(() => {
		loadDashboard();
	}, []);
	
	const loadDashboard = async () => {
		try {
			const response =
				await dashboardService.getUserDashboard();
			setDashboard(response.data.data);
		}
		catch (error) {
			console.log(error);
		}
	};
	if (!dashboard) {
		return (
			<div>
				Loading Dashboard...
			</div>
		)
	}
	return (
		<DashboardLayout>
		<div className="dashboard">
			<h1>
				Welcome {dashboard.fullName}
			</h1>
			<div className="stats-grid">
				<div className="dashboard-card">
					<h3>
						Meter Number
					</h3>
					<p>
						{dashboard.meterNumber || "No Meter"}
					</p>
				</div>
				<div className="dashboard-card">
					<h3>
						Latest Reading
					</h3>
					<p>
						{dashboard.latestReading || 0}
					</p>
				</div>
				<div className="dashboard-card">
					<h3>
						Current Bill
					</h3>
					<p>
						$
						{dashboard.currentBill || 0}
					</p>
				</div>
				<div className="dashboard-card">
					<h3>
						Payments
					</h3>
					<p>
						{dashboard.payments}
					</p>
				</div>
			</div>
			<div className="charts-container">
				<ConsumptionChart
					data={dashboard.totalConsumption}
				/>
				<BillChart
					amount={dashboard.currentBill}
				/>
			</div>
		</div>
		</DashboardLayout>
	)
}

export default Dashboard;