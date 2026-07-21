import React, { useEffect, useState } from "react";

import {
	getNotifications,
	markNotificationRead
}
	from "../../services/notificationService";



const Notifications = () => {


	const [notifications, setNotifications] = useState([]);



	useEffect(() => {

		load();

	}, []);



	const load = () => {

		getNotifications()
			.then(res => {

				setNotifications(
					res.data.data
				);

			});

	};



	return (

		<div>


			<h2>
				Notifications
			</h2>


			{
				notifications.map(n => (


					<div key={n.notificationId}>


						<p>
							{n.message}
						</p>


						<small>
							{n.type}
						</small>



						{
							!n.readStatus &&

							<button

								onClick={() => {

									markNotificationRead(
										n.notificationId
									)
										.then(load);

								}}

							>
								Mark Read
							</button>

						}


					</div>


				))
			}



		</div>


	);


};


export default Notifications;