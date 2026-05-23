<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<title>Readings</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body>
<h2>Meter Readings</h2>
<table border="1">
<tr>
<th>Date</th>
<th>Start</th>
<th>End</th>
<th>Total Units</th>
<th>Image</th>
</tr>
<c:forEach items="${list}" var="r">
<tr>
<td>${r.readingDate}</td>
<td>${r.startReading}</td>
<td>${r.endReading}</td>
<td>${r.totalUnits}</td>
<td>${r.imagePath}</td>
</tr>
</c:forEach>
</table>
</body>
</html>