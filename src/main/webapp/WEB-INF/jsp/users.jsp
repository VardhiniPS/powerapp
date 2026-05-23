<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Users - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <header class="navbar flex-between">
        <a href="/admin/dashboard" class="navbar-brand">PowerApp Admin</a>
        <ul class="navbar-links">
            <li><a href="/admin/dashboard" class="navbar-link">Admin Panel</a></li>
            <li><a href="/admin/users" class="navbar-link active">Users Directory</a></li>
            <li><a href="/logout" class="navbar-link navbar-link-btn btn-danger" style="box-shadow: none;">Logout</a></li>
        </ul>
    </header>

    <main class="container">
        <div class="flex-between" style="margin-top: 1rem; margin-bottom: 2rem;">
            <div>
                <h1 class="section-title">Users Directory</h1>
                <p style="color: var(--color-text-secondary); margin-top: 0.25rem;">A list of all users registered on the system.</p>
            </div>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>User ID</th>
                        <th>Full Name</th>
                        <th>Email Address</th>
                        <th>Role Account</th>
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
                                <td colspan="4" style="text-align: center; padding: 2rem; color: var(--color-text-muted);">
                                    No users currently registered.
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <div style="margin-top: 2rem;">
            <a href="/admin/dashboard" class="btn btn-secondary">Back to Admin Panel</a>
        </div>
    </main>

    <footer>
        <p>&copy; 2026 PowerApp Inc. All rights reserved.</p>
    </footer>
</body>
</html>
