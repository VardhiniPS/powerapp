import {
	useEffect,
	useState
} from "react";


import {
	Link
} from "react-router-dom";




import {
	getMyBills
} from "../../services/billService";


import "../../styles/bill.css";
import DashboardLayout from "../../layouts/DashboardLayout";



function BillList() {


	const [bills, setBills] = useState([]);




	useEffect(() => {


		loadBills();


	}, []);





	const loadBills = async () => {


		try {


			const response =
				await getMyBills();


			setBills(
				response.data
			);


		}
		catch (error) {

			console.log(error);

		}


	};





	return (



		<DashboardLayout>
			<h2>

				My Electricity Bills

			</h2>



			<div className="bill-grid">
				{

					bills.map(

						bill => (


							<div

								className="bill-card"

								key={bill.billId}

							>


								<div className="bill-header">

									⚡ Electricity Bill

								</div>



								<h4>

									{bill.billNumber}

								</h4>



								<p>

									Month:

									<b>

										{bill.billingMonth}

									</b>

								</p>



								<p>

									Units:

									{bill.unitsConsumed}

									kWh

								</p>



								<p>

									Amount:

									₹ {bill.amount}

								</p>



								<p>

									Due Date:

									{bill.dueDate}

								</p>



								<span

									className={

										bill.status === "PAID"

											?

											"paid"

											:

											"unpaid"

									}

								>

									{bill.status}

								</span>




								<br />


								<Link

									className="btn btn-primary mt-3"

									to={`/bills/${bill.billId}`}

								>

									View Bill

								</Link>



							</div>



						)

					)



				}


			</div>
		</DashboardLayout>



	);


}


export default BillList;