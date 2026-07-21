import React, { useEffect, useState } from "react";
import {
	getConsumptionReport
}
	from "../../services/reportService";

const ConsumptionReport = () => {

	const [data, setData] = useState([]);
	useEffect(() => {
		getConsumptionReport()
			.then(res => {
				setData(
					res.data.data
				);
			});
	}, []);
	return (
		<div>
			<h2>
				Monthly Consumption
			</h2>
			<table>
				<thead>
					<tr>
						<th>
							Month
						</th>

						<th>
							Units
						</th>
					</tr>
				</thead>
				<tbody>
					{
						data.map((d, index) => (
							<tr key={index}>
								<td>
									{d.month}
								</td>

								<td>
									{d.units}
								</td>
							</tr>
						))
					}
				</tbody>
			</table>
		</div>
	);
};

export default ConsumptionReport;