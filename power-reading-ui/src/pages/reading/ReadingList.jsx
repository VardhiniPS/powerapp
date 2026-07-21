import { useEffect, useState } from "react";
import { getMyReadings } from "../../services/readingService";
import "../../styles/reading.css";
import DashboardLayout from "../../layouts/DashboardLayout";

function ReadingList() {
	const [readings, setReadings] = useState([]);
	useEffect(() => { loadReadings(); }, []);
	const loadReadings = async () => {
		try {
			const response = await getMyReadings();
			setReadings(response.data);
		}
		catch (error) {
			console.log(error);
		}
	};
	return (

		<DashboardLayout>

			<h2>
				Electricity Readings
			</h2>
			<div className="table-container mt-4">
				<table className="table">
					<thead>
						<tr>
							<th>Date</th>
							<th>Meter</th>
							<th>Previous</th>
							<th>Current</th>
							<th>Consumed</th>
						</tr>
					</thead>
					<tbody>
						{
							readings.map(reading => (<tr key={reading.readingId}>
								<td>
									{reading.readingDate}
								</td>
								<td>
									{reading.meterNumber}
								</td>
								<td>
									{reading.previousReading}
									kWh
								</td>
								<td>
									{reading.currentReading}
									kWh
								</td>
								<td>
									<span className="consumption">
										{reading.unitsConsumed}
										kWh
									</span>
								</td>
							</tr>
							)
							)
						}
					</tbody>
				</table>
			</div>
		</DashboardLayout>
	);
}

export default ReadingList;