import { useState } from "react";
import { uploadReadingImage } from "../../services/readingService";

import "../../styles/reading.css";
import DashboardLayout from "../../layouts/DashboardLayout";

function UploadReading() {

	const [meterId, setMeterId] = useState("");
	const [month, setMonth] = useState("");
	const [image, setImage] = useState(null);

	const [loading, setLoading] = useState(false);

	const [message, setMessage] = useState("");

	const [response, setResponse] = useState(null);

	const handleSubmit = async (e) => {

		e.preventDefault();

		if (!image) {

			alert("Please choose a meter image.");

			return;
		}

		const formData = new FormData();

		formData.append("image", image);
		formData.append("meterId", meterId);
		formData.append("month", month);

		try {

			setLoading(true);

			const result = await uploadReadingImage(formData);

			setResponse(result.data);

			setMessage(result.message);

		} catch (error) {

			console.error(error);

			setMessage("Image upload failed.");

		} finally {

			setLoading(false);

		}

	};

	return (
		<DashboardLayout>
			<div className="upload-reading-container">

				<h2>Upload Meter Reading</h2>

				<form
					className="upload-form"
					onSubmit={handleSubmit}
				>

					<div className="mb-3">

						<label className="form-label">
							Meter ID
						</label>

						<input
							type="number"
							className="form-control"
							value={meterId}
							onChange={(e) => setMeterId(e.target.value)}
							required
						/>

					</div>

					<div className="mb-3">

						<label className="form-label">
							Billing Month
						</label>

						<input
							type="text"
							placeholder="July-2026"
							className="form-control"
							value={month}
							onChange={(e) => setMonth(e.target.value)}
							required
						/>

					</div>

					<div className="mb-4">

						<label className="form-label">
							Meter Image
						</label>

						<input
							type="file"
							accept="image/*"
							className="form-control"
							onChange={(e) => setImage(e.target.files[0])}
							required
						/>

					</div>

					<button
						className="btn btn-primary"
						disabled={loading}
					>

						{
							loading
								? "Uploading..."
								: "Upload Reading"
						}

					</button>

				</form>

				{
					message &&

					<div className="alert alert-success mt-4">

						<h5>{message}</h5>

						{
							response &&

							<>
								<p>
									Image :
									{" "}
									{response.imageName}
								</p>

								<p>
									OCR Reading :
									{" "}
									{response.extractedReading}
								</p>
							</>
						}

					</div>
				}

			</div>
			</DashboardLayout>
	);
	

}

export default UploadReading;