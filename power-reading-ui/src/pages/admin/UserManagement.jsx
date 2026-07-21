import { useEffect, useState } from "react";
import {
	getAdminUsers
} from "../../services/adminService";

import DashboardLayout from "../../layouts/DashboardLayout";


function UserManagement() {

	const [users, setUsers] = useState([]);


	useEffect(() => {

		loadUsers();

	}, []);



	const loadUsers = async () => {

		const response =
			await getAdminUsers();


		setUsers(
			response.data.data.content
		);

	};



	return (

		<DashboardLayout>

			<h2>
				User Management
			</h2>


			<table className="table">

				<thead>

					<tr>

						<th>Name</th>
						<th>Email</th>
						<th>Role</th>
						<th>Status</th>

					</tr>

				</thead>


				<tbody>

					{
						users.map(
							user => (

								<tr key={user.userId}>

									<td>{user.fullName}</td>

									<td>{user.email}</td>

									<td>{user.role}</td>

									<td>{user.status}</td>


								</tr>

							)

						)
					}


				</tbody>

			</table>


		</DashboardLayout>


	);


}

export default UserManagement;