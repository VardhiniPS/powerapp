import {
	useEffect,
	useState
} from "react";


import {
	useParams
} from "react-router-dom";


import DashboardLayout from "../../layouts/DashboardLayout";


import {
	getMeterById
} from "../../services/meterService";



function MeterDetails() {


	const { id } = useParams();



	const [meter, setMeter] = useState(null);




	useEffect(() => {


		load();


	}, []);




	const load = async () => {


		const response =
			await getMeterById(id);


		setMeter(
			response.data
		);


	};




	if (!meter) {

		return <h3>
			Loading...
		</h3>

	}




	return (


		<DashboardLayout>


			<div className="meter-details">


				<h2>

					Meter Details

				</h2>



				<h4>

					Meter Number:

					{meter.meterNumber}

				</h4>



				<hr />


				<p>

					Location:

					{meter.location}

				</p>



				<p>

					Meter Type:

					{meter.meterType}

				</p>



				<p>

					Status:

					{meter.status}

				</p>



				<h3>

					Current Reading

				</h3>


				<div className="reading-box">

					{meter.currentReading || 0}

					kWh

				</div>



			</div>


		</DashboardLayout>


	);


}



export default MeterDetails;