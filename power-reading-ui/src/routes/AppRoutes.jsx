import {
	Routes,
	Route,
	Navigate
} from "react-router-dom";


import Login from "../pages/auth/Login";
import Register from "../pages/auth/Register";
import ProtectedRoute from "../components/ProtectedRoute";
import Dashboard from "../pages/dashboard/Dashboard";
import Profile from "../pages/profile/Profile";
import MeterList from "../pages/meter/MeterList";
import MeterDetails from "../pages/meter/MeterDetails";
import ReadingList from "../pages/reading/ReadingList";
import ReadingHistory from "../pages/reading/ReadingHistory";
import BillList from "../pages/bill/BillList";
import BillDetails from "../pages/bill/BillDetails";
import PaymentPage from "../pages/payment/PaymentPage";
import PaymentHistory from "../pages/payment/PaymentHistory";
import PaymentDetails from "../pages/payment/PaymentDetails";

import Home from "../pages/Home";

import UploadReading from "../pages/reading/UploadReading";

import AdminDashboard from "../pages/admin/AdminDashboard";
import UserManagement from "../pages/admin/UserManagement";
import BillManagement from "../pages/admin/BillManagement";
import AdminBills from "../pages/admin/AdminBills";
import AssignMeter from "../pages/admin/AssignMeter";

import Notifications from "../pages/notificatioon/Notifications";
import ConsumptionReport from "../pages/report/ConsumptionReport";
import AdminRevenue from "../pages/admin/AdminRevenue";

function AppRoutes() {
	return (
		<Routes>
			<Route
				path="/"
				element={<Home />}
			/>
				/*<Route
				path="/"
				element={
					<Navigate to="/login" />
				}
			/>*/
			<Route
				path="/login"
				element={
					<Login />
				}
			/>
			<Route
				path="/register"
				element={
					<Register />
				}
			/>
			<Route
				path="/dashboard"
				element={
					<ProtectedRoute>
						<Dashboard />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/profile"
				element={
					<ProtectedRoute>
						<Profile />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/meters"
				element={
					<ProtectedRoute>
						<MeterList />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/meters/:id"
				element={
					<ProtectedRoute>
						<MeterDetails />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/readings"
				element={
					<ProtectedRoute>
						<ReadingList />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/readings/meter/:meterId"
				element={
					<ProtectedRoute>
						<ReadingHistory />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/bills"
				element={
					<ProtectedRoute>
						<BillList />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/bills/:id"
				element={
					<ProtectedRoute>
						<BillDetails />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/payment/:billId"
				element={
					<ProtectedRoute>
						<PaymentPage />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/payments"
				element={
					<ProtectedRoute>
						<PaymentHistory />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/payments/:id"
				element={
					<ProtectedRoute>
						<PaymentDetails />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/upload-reading"
				element={
					<ProtectedRoute>
						<UploadReading />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/admin/dashboard"
				element={
					<ProtectedRoute>
						<AdminDashboard />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/admin/users"
				element={
					<ProtectedRoute>
						<UserManagement />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/admin/bills"
				element={
					<ProtectedRoute>
						<BillManagement />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/admin/bills"
				element={
					<ProtectedRoute role="ADMIN">
						<AdminBills />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/admin/meter"
				element={
					<ProtectedRoute role="ADMIN">
						<AssignMeter />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/notifications"
				element={
					<ProtectedRoute>
						<Notifications />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/reports/consumption"
				element={
					<ProtectedRoute>
						<ConsumptionReport />
					</ProtectedRoute>
				}
			/>
			<Route
				path="/admin/revenue"
				element={
					<ProtectedRoute role="ADMIN">
						<AdminRevenue />
					</ProtectedRoute>
				}
			/>
		</Routes>
	);
}

export default AppRoutes;