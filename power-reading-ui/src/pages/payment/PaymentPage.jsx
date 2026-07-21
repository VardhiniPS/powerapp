import {
	useState
} from "react";


import {
	useParams,
	useNavigate
} from "react-router-dom";


import DashboardLayout from "../../layouts/DashboardLayout";


import {
	payBill
} from "../../services/paymentService";


import "../../styles/payment.css";



function PaymentPage() {


	const { billId } = useParams();


	const navigate = useNavigate();



	const [loading, setLoading] = useState(false);





	const handlePayment = async () => {


		try {


			setLoading(true);



			const response =

				await payBill(billId);



			alert(

				"Payment Successful\nTransaction ID: "

				+

				response.data.transactionId

			);



			navigate("/payments");


		}

		catch (error) {


			alert(

				"Payment Failed"

			);


		}

		finally {


			setLoading(false);


		}


	};





	return (


		<DashboardLayout>


			<div className="payment-box">


				<h2>

					Pay Electricity Bill

				</h2>



				<p>

					Bill ID:

					{billId}

				</p>




				<div className="payment-method">


					<h4>

						Select Payment Method

					</h4>



					<button>

						💳 Credit / Debit Card

					</button>



					<button>

						🏦 Net Banking

					</button>



					<button>

						📱 UPI

					</button>


				</div>




				<button

					className="btn btn-success"

					onClick={handlePayment}

					disabled={loading}

				>


					{

						loading

							?

							"Processing..."

							:

							"Pay Now"

					}


				</button>



			</div>



		</DashboardLayout>


	);


}


export default PaymentPage;