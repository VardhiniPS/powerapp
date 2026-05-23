<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign In - PowerApp</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body class="login-body flex-center" style="min-height: 100vh;">
    <div class="home-bg-glow"></div>
    
    <div class="form-box">
        <div class="glass-card">
            <h2>Sign In</h2>
            <p style="text-align: center; color: var(--color-text-secondary); margin-bottom: 2rem; font-size: 0.9rem;">
                Enter your credentials to access the PowerApp dashboard
            </p>
            
            <c:if test="${param.error != null}">
                <div class="badge badge-danger" style="display: block; width: 100%; text-align: center; padding: 0.75rem; margin-bottom: 1.5rem; border-radius: var(--border-radius-sm);">
                    Invalid username or password.
                </div>
            </c:if>
            
            <c:if test="${param.logout != null}">
                <div class="badge badge-success" style="display: block; width: 100%; text-align: center; padding: 0.75rem; margin-bottom: 1.5rem; border-radius: var(--border-radius-sm);">
                    You have been successfully logged out.
                </div>
            </c:if>

            <form action="/login" method="post">
                <div class="form-group">
                    <label for="username">Username</label>
                    <input type="text" id="username" name="username" placeholder="Enter username" required autocomplete="username">
                </div>
                
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" placeholder="Enter password" required autocomplete="current-password">
                </div>
                
                <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 1.5rem;">Sign In</button>
            </form>
            
            <div style="text-align: center; margin-top: 1.5rem; font-size: 0.9rem;">
                <span style="color: var(--color-text-secondary);">Don't have an account?</span>
                <a href="/register" style="color: var(--color-primary); text-decoration: none; font-weight: 600; margin-left: 0.25rem;">Sign Up</a>
            </div>
            
            <div style="text-align: center; margin-top: 1rem; font-size: 0.8rem; color: var(--color-text-muted);">
                Demo Accounts: user / user123 &nbsp;|&nbsp; admin / admin123
            </div>
        </div>
    </div>
</body>
</html>