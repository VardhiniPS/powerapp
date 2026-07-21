import React, { useState } from "react";

import {
	assignMeter
}
	from "../../services/adminService";


const AssignMeter = () => {


	const [userId, setUserId] = useState("");

	const [meterNumber, setMeterNumber] = useState("");



	const submit = () => {


		assignMeter(
			userId,
			{
				meterNumber: meterNumber
			}

		)
			.then(() => {

				alert(
					"Meter assigned successfully"
				);

			});


	};



	return (

		<div>


			<h2>
				Assign Meter
			</h2>


			<input

				placeholder="User Id"

				value={userId}

				onChange={
					e => setUserId(e.target.value)
				}

			/>



			<input

				placeholder="Meter Number"

				value={meterNumber}

				onChange={
					e => setMeterNumber(e.target.value)
				}

			/>



			<button
				onClick={submit}
			>

				Assign

			</button>



		</div>


	);


};


export default AssignMeter;