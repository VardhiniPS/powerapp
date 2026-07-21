import {
	BarChart,
	Bar,
	XAxis,
	YAxis,
	Tooltip,
	ResponsiveContainer
}
	from "recharts";

function ConsumptionChart({ data }) {
	const chartData = [
		{
			name: "Consumption",
			units: data || 0
		}
	];
	return (
		<div className="chart-card">
			<h3>
				Energy Consumption
			</h3>
			<ResponsiveContainer width="100%" height={300}>
				<BarChart data={chartData}>
					<XAxis dataKey="name" />
					<YAxis />
					<Tooltip />
					<Bar dataKey="units" />
				</BarChart>
			</ResponsiveContainer>
		</div>
	)
}

export default ConsumptionChart;