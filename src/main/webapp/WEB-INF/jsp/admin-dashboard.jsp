<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <header class="navbar flex-between">
        <a href="/admin/dashboard" class="navbar-brand">PowerApp Admin</a>
        <ul class="navbar-links">
            <li><a href="/admin/dashboard" class="navbar-link active">Admin Panel</a></li>
            <li><a href="/logout" class="navbar-link navbar-link-btn btn-danger" style="box-shadow: none;">Logout</a></li>
        </ul>
    </header>

    <main class="container">
        <div class="dashboard-header">
            <h1>Control Center</h1>
            <p style="color: var(--color-text-secondary);">Manage users, verify meter readings, and audit consumption reports.</p>
        </div>

        <section class="dashboard-grid">
            <div class="stat-card">
                <div class="stat-icon primary">👥</div>
                <div class="stat-info">
                    <span class="stat-label">Total Users</span>
                    <span class="stat-value">5</span>
                </div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon success">📥</div>
                <div class="stat-info">
                    <span class="stat-label">Total Submissions</span>
                    <span class="stat-value">12</span>
                </div>
            </div>

            <div class="stat-card">
                <div class="stat-icon accent">⚡</div>
                <div class="stat-info">
                    <span class="stat-label">Avg Consumption</span>
                    <span class="stat-value">142 kWh</span>
                </div>
            </div>
        </section>

        <!-- Users Section -->
        <div class="flex-between" style="margin-top: 2rem; margin-bottom: 1rem;">
            <h2 class="section-title">Registered Users</h2>
        </div>
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Role</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty users}">
                            <c:forEach items="${users}" var="u">
                                <tr>
                                    <td>#${u.id}</td>
                                    <td style="font-weight: 600; color: var(--color-text-primary);">${u.fullName}</td>
                                    <td>${u.email}</td>
                                    <td>
                                        <span class="badge ${u.role == 'ADMIN' ? 'badge-success' : 'badge-primary'}">
                                            ${u.role}
                                        </span>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="4" style="text-align: center; color: var(--color-text-muted);">No users registered yet.</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <!-- Readings Section -->
        <div class="flex-between" style="margin-top: 3rem; margin-bottom: 1rem;">
            <h2 class="section-title">Meter Submissions</h2>
        </div>
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Date</th>
                        <th>Start Value</th>
                        <th>End Value</th>
                        <th>Total Units</th>
                        <th>Proof Image</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty readings}">
                            <c:forEach items="${readings}" var="r">
                                <tr>
                                    <td>#${r.id}</td>
                                    <td>${r.readingDate}</td>
                                    <td>${r.startReading}</td>
                                    <td>${r.endReading}</td>
                                    <td style="font-weight: 600; color: var(--color-primary);">${r.totalUnits} Units</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty r.imagePath}">
                                                <a href="/uploads/${r.imagePath}" target="_blank">
                                                    <img src="/uploads/${r.imagePath}" class="table-image" alt="Meter Proof">
                                                </a>
                                            </c:when>
                                            <c:otherwise>
                                                <span style="color: var(--color-text-muted); font-size: 0.85rem;">No Image</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="6" style="text-align: center; color: var(--color-text-muted);">No meter submissions logged.</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </main>

    <footer>
        <p>&copy; 2026 PowerApp Inc. All rights reserved.</p>
    </footer>
</body>
</html>
