// eslint-disable-next-line no-unused-vars
import React, { useEffect, useState } from "react";
import { getAllAdminBills } from "../../services/adminBillService";


const BillManagement = () => {


	const [bills, setBills] = useState([]);


	useEffect(() => {

		loadBills();

	}, []);



	const loadBills = async () => {

		try {

			const response =
				await getAllAdminBills();


			setBills(response.data.data);


		} catch (error) {

			console.log(error);

		}

	};



	return (

		<div>

			<h2>
				Bill Management
			</h2>


			<table border="1">

				<thead>

					<tr>

						<th>Bill ID</th>
						<th>Customer</th>
						<th>Email</th>
						<th>Amount</th>
						<th>Month</th>
						<th>Status</th>

					</tr>

				</thead>


				<tbody>

					{
						bills.map(
							bill => (

								<tr key={bill.billId}>

									<td>
										{bill.billId}
									</td>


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


export default BillManagement;