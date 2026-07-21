import React from "react";

import {
	BarChart,
	Bar,
	XAxis,
	YAxis,
	Tooltip
}
	from "recharts";


const AdminChart = ({ data }) => {


	return (

		<BarChart

			width={500}

			height={300}

			data={data}

		>


			<XAxis dataKey="name" />


			<YAxis />


			<Tooltip />


			<Bar dataKey="value" />


		</BarChart>


	);


};


export default AdminChart;