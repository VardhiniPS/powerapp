<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <header class="navbar flex-between">
        <a href="/dashboard" class="navbar-brand">PowerApp</a>
        <ul class="navbar-links">
            <li><a href="/dashboard" class="navbar-link active">Dashboard</a></li>
            <li><a href="/user/readings" class="navbar-link">View Readings</a></li>
            <li><a href="/user/add-reading" class="navbar-link">Add Reading</a></li>
            <li><a href="/logout" class="navbar-link navbar-link-btn btn-danger" style="box-shadow: none;">Logout</a></li>
        </ul>
    </header>

    <main class="container">
        <div class="dashboard-header">
            <h1>Welcome Back!</h1>
            <p style="color: var(--color-text-secondary);">Here is your power consumption overview for this month.</p>
        </div>

        <section class="dashboard-grid">
            <div class="stat-card">
                <div class="stat-icon primary">⚡</div>
                <div class="stat-info">
                    <span class="stat-label">Active Power Plan</span>
                    <span class="stat-value" style="font-size: 1.3rem;">Standard Domestic</span>
                </div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon success">🔌</div>
                <div class="stat-info">
                    <span class="stat-label">Daily Average</span>
                    <span class="stat-value" style="font-size: 1.3rem;">12.4 Units</span>
                </div>
            </div>

            <div class="stat-card">
                <div class="stat-icon accent">💰</div>
                <div class="stat-info">
                    <span class="stat-label">Estimated Bill</span>
                    <span class="stat-value" style="font-size: 1.3rem;">$45.50</span>
                </div>
            </div>
        </section>

        <section class="dashboard-grid">
            <div class="glass-card" style="display: flex; flex-direction: column; justify-content: space-between; min-height: 250px;">
                <div>
                    <h3 style="margin-bottom: 0.75rem; font-size: 1.4rem;">Record New Reading</h3>
                    <p style="color: var(--color-text-secondary); margin-bottom: 1.5rem; font-size: 0.95rem;">
                        Log your latest meter readings and upload a image of the meter console. 
                    </p>
                </div>
                <a href="/user/add-reading" class="btn btn-primary" style="width: fit-content;">Add Reading ➔</a>
            </div>

            <div class="glass-card" style="display: flex; flex-direction: column; justify-content: space-between; min-height: 250px;">
                <div>
                    <h3 style="margin-bottom: 0.75rem; font-size: 1.4rem;">Consumption Log</h3>
                    <p style="color: var(--color-text-secondary); margin-bottom: 1.5rem; font-size: 0.95rem;">
                        Review all your past submissions, calculated power units, and uploaded proof images.
                    </p>
                </div>
                <a href="/user/readings" class="btn btn-secondary" style="width: fit-content;">View History</a>
            </div>
        </section>
    </main>

    <footer>
        <p>&copy; 2026 PowerApp Inc. All rights reserved.</p>
    </footer>
</body>
</html>