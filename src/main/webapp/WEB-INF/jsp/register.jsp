<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign Up - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body class="login-body flex-center" style="min-height: 100vh;">
    <div class="home-bg-glow"></div>
    
    <div class="form-box" style="max-width: 500px;">
        <div class="glass-card">
            <h2>Create Account</h2>
            <p style="text-align: center; color: var(--color-text-secondary); margin-bottom: 2rem; font-size: 0.9rem;">
                Join PowerApp to track your daily meter readings and energy bills.
            </p>
            
            <form action="/register" method="post">
                <div class="form-group">
                    <label for="fullName">Full Name</label>
                    <input type="text" id="fullName" name="fullName" placeholder="Enter full name" required>
                </div>

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" id="email" name="email" placeholder="Enter email" required>
                </div>

                <div class="form-group">
                    <label for="username">Username</label>
                    <input type="text" id="username" name="username" placeholder="Choose username" required>
                </div>
                
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" placeholder="Choose password" required>
                </div>

                <div class="form-group">
                    <label for="role">Register As</label>
                    <select id="role" name="role" required>
                        <option value="USER">User (Submit Readings)</option>
                        <option value="ADMIN">Administrator</option>
                    </select>
                </div>
                
                <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 1.5rem;">Sign Up</button>
            </form>
            
            <div style="text-align: center; margin-top: 1.5rem; font-size: 0.9rem;">
                <span style="color: var(--color-text-secondary);">Already have an account?</span>
                <a href="/login" style="color: var(--color-primary); text-decoration: none; font-weight: 600; margin-left: 0.25rem;">Sign In</a>
            </div>
        </div>
    </div>
</body>
</html>
