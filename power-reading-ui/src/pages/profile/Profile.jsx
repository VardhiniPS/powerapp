import {
	useEffect,
	useState
} from "react";

import {
	getProfile,
	updateProfile
} from "../../services/userService";


import "../../styles/profile.css";
import DashboardLayout from "../../layouts/DashboardLayout";



function Profile() {


	const [profile, setProfile] = useState({

		fullName: "",
		email: "",
		phone: "",
		address: "",
		role: ""

	});



	const [loading, setLoading] = useState(true);



	const loadProfile = async () => {


		try {


			const response =
				await getProfile();



			setProfile(
				response.data
			);



			setLoading(false);


		}

		catch (error) {

			console.log(error);

		}


	};




	useEffect(() => {


		loadProfile();


	}, []);





	const handleChange = (e) => {


		setProfile({

			...profile,

			[e.target.name]:
				e.target.value


		});


	};






	const saveProfile = async () => {


		try {


			await updateProfile({

				fullName: profile.fullName,

				phone: profile.phone,

				address: profile.address


			});


			alert(
				"Profile updated successfully"
			);



		}

		catch {


			alert(
				"Update failed"
			);


		}


	};





	if (loading) {


		return <h3>
			Loading...
		</h3>


	}





	return (
		<DashboardLayout>

			<div className="profile-container">

				<h2>

					My Profile

				</h2>





				<div className="profile-card">
						<div className="profile-avatar">
							👤
						</div>

						<div className="profile-form">

							<div className="form-group">
								<label>Full Name</label>
								<input
									className="form-control"
									name="fullName"
									value={profile.fullName}
									onChange={handleChange}
								/>
							</div>

							<div className="form-group">
								<label>Email</label>
								<input
									className="form-control"
									value={profile.email}
									disabled
								/>
							</div>

							<div className="form-group">
								<label>Phone</label>
								<input
									className="form-control"
									name="phone"
									value={profile.phone}
									onChange={handleChange}
								/>
							</div>

							<div className="form-group">
								<label>Address</label>
								<input
									className="form-control"
									name="address"
									value={profile.address}
									onChange={handleChange}
								/>
							</div>

							<div className="form-group full-width">
								<label>Role</label>
								<input
									className="form-control"
									value={profile.role}
									disabled
								/>
							</div>

						</div>

						<div className="button-area">
							<button
								className="save-btn"
								onClick={saveProfile}
							>
								Save Changes
							</button>
						</div>
					</div>

				</div>
		</DashboardLayout>
	);


}



export default Profile;