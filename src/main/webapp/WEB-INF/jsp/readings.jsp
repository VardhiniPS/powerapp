<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Consumption Log - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <header class="navbar flex-between">
        <a href="/dashboard" class="navbar-brand">PowerApp</a>
        <ul class="navbar-links">
            <li><a href="/dashboard" class="navbar-link">Dashboard</a></li>
            <li><a href="/user/readings" class="navbar-link active">View Readings</a></li>
            <li><a href="/user/add-reading" class="navbar-link">Add Reading</a></li>
            <li><a href="/logout" class="navbar-link navbar-link-btn btn-danger" style="box-shadow: none;">Logout</a></li>
        </ul>
    </header>

    <main class="container">
        <div class="flex-between" style="margin-top: 1rem; margin-bottom: 2rem;">
            <div>
                <h1 class="section-title">Consumption Log</h1>
                <p style="color: var(--color-text-secondary); margin-top: 0.25rem;">A chronological list of your submitted energy meter readings.</p>
            </div>
            <a href="/user/add-reading" class="btn btn-primary">+ Add New Reading</a>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>Submition Date</th>
                        <th>Start Value (kWh)</th>
                        <th>End Value (kWh)</th>
                        <th>Consumed Units</th>
                        <th>Meter Proof Image</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty list}">
                            <c:forEach items="${list}" var="r">
                                <tr>
                                    <td style="font-weight: 600; color: var(--color-text-primary);">${r.readingDate}</td>
                                    <td>${r.startReading}</td>
                                    <td>${r.endReading}</td>
                                    <td style="font-weight: 700; color: var(--color-primary);">${r.totalUnits} Units</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty r.imagePath}">
                                                <a href="/uploads/${r.imagePath}" target="_blank">
                                                    <img src="/uploads/${r.imagePath}" class="table-image" alt="Meter Proof">
                                                </a>
                                            </c:when>
                                            <c:otherwise>
                                                <span style="color: var(--color-text-muted); font-size: 0.85rem;">No Image Uploaded</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="5" style="text-align: center; padding: 3rem; color: var(--color-text-muted);">
                                    <div style="font-size: 2.5rem; margin-bottom: 0.5rem;">📊</div>
                                    <p>No meter readings submitted yet.</p>
                                    <a href="/user/add-reading" class="btn btn-secondary" style="margin-top: 1rem; font-size: 0.85rem;">Submit Your First Reading</a>
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <div style="margin-top: 2rem;">
            <a href="/dashboard" class="btn btn-secondary">Back to Dashboard</a>
        </div>
    </main>

    <footer>
        <p>&copy; 2026 PowerApp Inc. All rights reserved.</p>
    </footer>
</body>
</html>