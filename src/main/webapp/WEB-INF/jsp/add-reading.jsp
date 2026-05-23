<!DOCTYPE html>
<html>
<head>
<title>Add Reading</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body class="dashboard-body">
<div class="form-box">
<h2>Add Meter Reading</h2>
<form action="/user/save-reading"
method="post"
enctype="multipart/form-data">
<input type="number" step="0.01"
name="startReading"
placeholder="Start Reading"
required>
<input type="number" step="0.01"
name="endReading"
placeholder="End Reading"
required>
<input type="file"
name="image"
required>
<button type="submit">Save Reading</button>
</form>
</div>
</body>
</html>