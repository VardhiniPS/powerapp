import {
	useEffect,
	useState
} from "react";


/*import {
	getPayments
} from "../../services/paymentService";
*/

import { getPaymentHistory } from "../../services/paymentService"

import "../../styles/payment.css";

import DashboardLayout from "../../layouts/DashboardLayout";

function PaymentHistory() {


	const [payments, setPayments] = useState([]);




	useEffect(() => {


		loadPayments();


	}, []);




	const loadPayments = async () => {

		try {

			const response = await getPaymentHistory();

			console.log(response.data);

			setPayments(response.data);

		}
		catch (error) {

			console.log(error);

		}

	};




	return (
		<DashboardLayout>

			<h2>

				Payment History

			</h2>



			{

				payments.map(

					payment => (


						<div

							className="payment-card"

							key={payment.paymentId}

						>


							<h4>

								{payment.transactionId}

							</h4>


							<p>

								Bill:

								{payment.billNumber}

							</p>



							<p>

								Amount:

								₹ {payment.amount}

							</p>



							<p>

								Date:

								{payment.paymentDate}

							</p>



							<span className="success">

								{payment.status}

							</span>



						</div>


					)


				)


			}

		</DashboardLayout>

	);


}


export default PaymentHistory;