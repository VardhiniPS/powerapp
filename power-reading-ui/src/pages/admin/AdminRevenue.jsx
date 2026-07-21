import React, { useEffect, useState } from "react";

import {
	getRevenueReport
}
	from "../../services/reportService";


const AdminRevenue = () => {


	const [revenue, setRevenue] = useState(0);



	useEffect(() => {


		getRevenueReport()

			.then(res => {


				setRevenue(
					res.data.data
				);


			});


	}, []);



	return (

		<div>


			<h2>
				Total Revenue
			</h2>


			<h1>
				${revenue}
			</h1>


		</div>

	);


};


export default AdminRevenue;