<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body>
<h1>Admin Dashboard</h1>
<h2>Users</h2>
<table border="1">
<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Role</th>
</tr>
<c:forEach items="${users}" var="u">
<tr>
<td>${u.id}</td>
<td>${u.fullName}</td>
<td>${u.email}</td>
<td>${u.role}</td>
</tr>
</c:forEach>
</table>
<h2>Meter Readings</h2>
<table border="1">
<tr>
<th>Date</th>
<th>Units</th>
</tr>
<c:forEach items="${readings}" var="r">
<tr>
<td>${r.readingDate}</td>
<td>${r.totalUnits}</td>
</tr>
</c:forEach>
</table>
</body>
</html>
