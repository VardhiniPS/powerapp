import React, { useEffect, useState } from "react";

import {
	getAdminBills
}
	from "../../services/adminService";


const AdminBills = () => {


	const [bills, setBills] = useState([]);



	useEffect(() => {

		loadBills();

	}, []);



	const loadBills = () => {


		getAdminBills()
			.then(res => {


				console.log(res.data);


				setBills(
					res.data.data
				);


			});


	};



	return (

		<div>


			<h2>
				Admin Billing Management
			</h2>


			<table>


				<thead>

					<tr>

						<th>
							Customer
						</th>

						<th>
							Email
						</th>

						<th>
							Amount
						</th>

						<th>
							Month
						</th>

						<th>
							Status
						</th>


					</tr>

				</thead>


				<tbody>


					{
						bills.map(
							bill => (


								<tr key={bill.billId}>


									<td>
										{bill.customerName}
									</td>


									<td>
										{bill.email}
									</td>


									<td>
										{bill.amount}
									</td>


									<td>
										{bill.month}
									</td>


									<td>
										{bill.status}
									</td>


								</tr>


							)
						)
					}


				</tbody>


			</table>


		</div>

	);


};


export default AdminBills;