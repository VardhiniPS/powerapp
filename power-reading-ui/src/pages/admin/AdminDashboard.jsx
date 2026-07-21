import React, { useEffect, useState } from "react";

import {
	getAdminDashboard
}
	from "../../services/adminService";


const AdminDashboard = () => {


	const [data, setData] = useState({});



	useEffect(() => {


		getAdminDashboard()

			.then(res => {


				console.log(res.data);


				setData(
					res.data.data
				);


			});


	}, []);



	return (

		<div>


			<h1>
				Admin Dashboard
			</h1>



			<div className="dashboard-cards">


				<div>

					<h3>
						Users
					</h3>

					<p>
						{data.totalUsers}
					</p>

				</div>



				<div>

					<h3>
						Meters
					</h3>

					<p>
						{data.totalMeters}
					</p>

				</div>



				<div>

					<h3>
						Bills
					</h3>

					<p>
						{data.totalBills}
					</p>

				</div>



				<div>

					<h3>
						Revenue
					</h3>

					<p>
						${data.totalRevenue}
					</p>

				</div>



			</div>


		</div>


	);


};


export default AdminDashboard;