import {
	PieChart,
	Pie,
	Cell,
	Tooltip,
	ResponsiveContainer
}
	from "recharts";

function BillChart({ amount }) {
	const data = [
		{
			name: "Current Bill",
			value: amount || 0
		},
		{
			name: "Paid",
			value: 100
		}
	];
	return (
		<div className="chart-card">
			<h3>
				Bill Status
			</h3>
			<ResponsiveContainer width="100%" height={300}>
				<PieChart>
					<Pie
						data={data}
						dataKey="value"
						cx="50%"
						cy="50%"
						outerRadius={100}
						label
					>
						{
							data.map((entry, index) => (
								<Cell key={index} />
							))
						}
					</Pie>
					<Tooltip />
				</PieChart>
			</ResponsiveContainer>
		</div>
	)
}

export default BillChart;