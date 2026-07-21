import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import DashboardLayout from "../../layouts/DashboardLayout";
import { getBillById } from "../../services/billService";
//import { Link } from "react-router-dom";
import { downloadInvoice } from "../../api/api";
import { payBill } from "../../services/paymentService";

function BillDetails() {
	const { id } = useParams();
	const [bill, setBill] = useState(null);
	//useEffect(() => { load(); }, []);
	useEffect(() => { load(); }, [id]);
	/*const load = async () => {
		const response = await getBillById(id);
		setBill(
			response.data
		);
	};*/
	/*const load = async () => {
		const response = await getBillById(id);
		console.log("Bill API Response:", response.data);
		setBill(response.data.data);
	};*/
	const load = async () => {
		try{
		const response =
		           await getBillById(id);
		       console.log(
		           "FULL RESPONSE:",
		           response
		       );
		       console.log(
		           "RESPONSE DATA:",
		           response.data
		       );
		       setBill(
		           response.data.data
		       );


		   }
		   catch(error){

		       console.error(
		           "Error loading bill:",
		           error
		       );

		   }
	};
	/*const handleDownload = async () => {
		const file = await downloadBill(id);
		const url = window.URL.createObjectURL(file);
		const link = document.createElement("a");
		link.href = url;
		link.download = "electricity-bill.pdf";
		link.click();
	};*/

	const handleDownload = async () => {

		try {

			console.log("Bill ID:", bill.id);


			const response =
				await downloadInvoice(bill.billId);


			const file =
				new Blob(
					[response.data],
					{
						type: "application/pdf"
					}
				);


			const url =
				window.URL.createObjectURL(file);


			const link =
				document.createElement("a");


			link.href = url;


			link.download =
				"electricity-invoice.pdf";


			link.click();


		}
		catch (error) {

			console.error(error);

		}

	};

	if (!bill) {
		return <h3>Loading...</h3>
	}

	const handlePayment = async () => {

	    try {

	        const response =
	            await payBill(
	                bill.billId
	            );

	        alert(response.message);

	        await load();

	    }
	    catch (error) {

	        console.error(error);

	        alert(
	            error.response?.data?.message ||
	            "Payment failed"
	        );

	    }

	};
	return (
		<DashboardLayout>
			<div className="bill-details">
				<h2>Bill Details</h2>
				<hr />
				<h4>
					Bill Number:
					{bill.billNumber}
				</h4>
				<p>
					Billing Month:
					{bill.billingMonth}
				</p>
				<p>
					Meter:
					{bill.meterNumber}
				</p>
				<p>
					Units Consumed:
					{bill.unitsConsumed}
					kWh
				</p>
				<h2>
					₹ {bill.amount}
				</h2>
				<p>
					Due Date:
					{bill.dueDate}
				</p>
				<p>
					Status:
					{bill.status}
				</p>
				<button
					className="btn btn-success"
					onClick={handleDownload}
				>Download Invoice PDF</button>
				<button
					className="btn btn-success ms-3"
					onClick={handlePayment}
					disabled={
						bill.status === "PAID"
					}
				>
					{
						bill.status === "PAID"
							?
							"Paid"
							:
							"Pay Now"
					}
				</button>
			</div>
		</DashboardLayout>
	);

}

export default BillDetails;