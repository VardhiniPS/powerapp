import {

	BarChart,
	Bar,
	XAxis,
	YAxis,
	Tooltip

} from "recharts";


const RevenueChart = ({ data }) => {


	return (

		<BarChart

			width={600}

			height={300}

			data={data}


		>


			<XAxis dataKey="month" />

			<YAxis />


			<Tooltip />


			<Bar dataKey="amount" />


		</BarChart>


	)

}


export default RevenueChart;