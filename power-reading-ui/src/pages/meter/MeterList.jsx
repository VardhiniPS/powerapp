import {
	useEffect,
	useState
} from "react";


import {
	Link
} from "react-router-dom";

import {
	getMyMeters
} from "../../services/meterService";


import "../../styles/meter.css";
import DashboardLayout from "../../layouts/DashboardLayout";



function MeterList() {


	const [meters, setMeters] = useState([]);




	useEffect(() => {


		loadMeters();


	}, []);





	const loadMeters = async () => {


		try {


			const response =
				await getMyMeters();


			setMeters(
				response.data
			);


		}

		catch (error) {

			console.log(error);

		}


	};





	return (
		<DashboardLayout>
			<h2>My Meters</h2>
			<div className="row mt-4">


				{

					meters.map(
						meter => (



							<div

								className="col-md-4 mb-4"

								key={meter.meterId}

							>


								<div className="meter-card">


									<div className="meter-icon">

										⚡

									</div>



									<h4>

										{meter.meterNumber}

									</h4>



									<p>

										Location:

										<br />

										{meter.location}

									</p>



									<p>

										Type:

										<b>
											{meter.meterType}
										</b>

									</p>




									<span

										className="status-active"

									>

										{meter.status}

									</span>




									<Link

										className="btn btn-primary mt-3"

										to={`/meters/${meter.meterId}`}

									>

										View Details

									</Link>



								</div>


							</div>



						)

					)

				}



			</div>

		</DashboardLayout>
	);


}



export default MeterList;