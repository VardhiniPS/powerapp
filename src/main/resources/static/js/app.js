function validateReading() {
	let start = document.getElementById("start").value;
	let end = document.getElementById("end").value;
	if (parseFloat(end) < parseFloat(start)) {
		alert("End reading must be greater than start reading");
		return false;
	}
	return true;
}