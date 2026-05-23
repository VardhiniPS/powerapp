<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>PowerApp - Smart Energy Management</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="home-bg-glow"></div>
    
    <header class="navbar flex-between">
        <a href="/" class="navbar-brand">PowerApp</a>
        <ul class="navbar-links">
            <li><a href="/login" class="navbar-link navbar-link-btn">Sign In</a></li>
        </ul>
    </header>

    <main class="container">
        <section class="hero">
            <h1>Track, Manage, & Optimize Your Energy Consumption</h1>
            <p>A smart, intuitive platform for tracking daily power meter readings, calculating automatic consumption rates, and instantly generating bills.</p>
            <div class="btn-group flex-center">
                <a href="/login" class="btn btn-primary">Get Started ➔</a>
            </div>
        </section>

        <section class="dashboard-grid">
            <div class="glass-card flex-center" style="flex-direction: column; text-align: center; gap: 1rem;">
                <div class="stat-icon primary">📊</div>
                <h3>Daily Tracking</h3>
                <p style="color: var(--color-text-secondary); font-size: 0.95rem;">Log daily meter readings with image proofs to ensure precise energy recording.</p>
            </div>
            
            <div class="glass-card flex-center" style="flex-direction: column; text-align: center; gap: 1rem;">
                <div class="stat-icon success">⚡</div>
                <h3>Smart Insights</h3>
                <p style="color: var(--color-text-secondary); font-size: 0.95rem;">Automated calculations of unit consumption deltas and peak usage statistics.</p>
            </div>

            <div class="glass-card flex-center" style="flex-direction: column; text-align: center; gap: 1rem;">
                <div class="stat-icon accent">📄</div>
                <h3>Instant Reports</h3>
                <p style="color: var(--color-text-secondary); font-size: 0.95rem;">Export clean PDF reports for your consumption and billing cycles anytime.</p>
            </div>
        </section>
    </main>

    <footer>
        <p>&copy; 2026 PowerApp Inc. All rights reserved.</p>
    </footer>
</body>
</html>