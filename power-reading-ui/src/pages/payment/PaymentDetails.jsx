import {
	useEffect,
	useState
} from "react";


import {
	useParams
} from "react-router-dom";


import DashboardLayout from "../../layouts/DashboardLayout";


import {
	getPaymentById
} from "../../services/paymentService";



function PaymentDetails() {


	const { id } = useParams();


	const [payment, setPayment] = useState(null);




	useEffect(() => {


		load();


	}, []);





	const load = async () => {


		const response =

			await getPaymentById(id);



		setPayment(

			response.data

		);


	};





	if (!payment)

		return <h3>Loading...</h3>;





	return (

		<DashboardLayout>


			<div className="payment-box">


				<h2>

					Payment Receipt

				</h2>


				<hr />


				<p>

					Transaction ID:

					{payment.transactionId}

				</p>


				<p>

					Amount:

					₹ {payment.amount}

				</p>


				<p>

					Status:

					{payment.status}

				</p>


				<p>

					Date:

					{payment.paymentDate}

				</p>


			</div>


		</DashboardLayout>

	);


}


export default PaymentDetails;