<%-- 
    Document   : register
    Created on : May 25, 2026, 2:52:03 PM
    Author     : NQ9
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>AutoWash Pro - Register</title>
        <link rel="stylesheet" href="../assets/css/iter1.css">
    </head>
    <body>
        <div class="auth-container">
            <h1>AutoWash Pro</h1>
            <h2>Register</h2>

            <div id="messageBox" class="message"></div>

            <form id="registerForm">
                <div class="form-group">
                    <label>Full Name</label>
                    <input type="text" id="fullName" required>
                </div>

                <div class="form-group">
                    <label>Email</label>
                    <input type="email" id="email" required>
                </div>

                <div class="form-group">
                    <label>Phone Number</label>
                    <input type="text" id="phoneNumber" required>
                </div>

                <div class="form-group">
                    <label>Password</label>
                    <input type="password" id="password" required>
                </div>

                <div class="form-group">
                    <label>Confirm Password</label>
                    <input type="password" id="confirmPassword" required>
                </div>

                <button type="submit">Register</button>
            </form>

            <p>
                Already have an account?
                <a href="login.jsp">Login here</a>
            </p>
        </div>

        <script src="../assets/js/auth.js"></script>
    </body>
</html>
