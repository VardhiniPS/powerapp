import {
	useEffect,
	useState
} from "react";


import {
	useParams
} from "react-router-dom";


import DashboardLayout from "../../layouts/DashboardLayout";


import {
	getMeterReadings
} from "../../services/readingService";



function ReadingHistory() {


	const { meterId } = useParams();


	const [readings, setReadings] = useState([]);




	useEffect(() => {


		load();


	}, []);




	const load = async () => {


		const response =
			await getMeterReadings(meterId);


		setReadings(
			response.data
		);


	};




	return (

		<DashboardLayout>


			<h2>

				Meter Reading History

			</h2>



			{

				readings.map(

					item => (


						<div

							className="reading-card"

							key={item.readingId}

						>


							<h5>

								{item.readingDate}

							</h5>


							<p>

								Previous:

								{item.previousReading}
								kWh

							</p>


							<p>

								Current:

								{item.currentReading}
								kWh

							</p>


							<p>

								Consumed:

								<b>

									{item.unitsConsumed}
									kWh

								</b>

							</p>


						</div>


					)

				)

			}



		</DashboardLayout>

	);


}


export default ReadingHistory;