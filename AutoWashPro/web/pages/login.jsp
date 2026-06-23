<%-- 
    Document   : login
    Created on : May 25, 2026, 2:51:54 PM
    Author     : NQ9
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>AutoWash Pro - Login</title>
        <link rel="stylesheet" href="../assets/css/iter1.css">
    </head>
    <body>
        <div class="auth-container">
            <h1>AutoWash Pro</h1>
            <h2>Login</h2>

            <div id="messageBox" class="message"></div>

            <form id="loginForm">
                <div class="form-group">
                    <label>Email or Phone</label>
                    <input type="text" id="emailOrPhone" required>
                </div>

                <div class="form-group">
                    <label>Password</label>
                    <input type="password" id="password" required>
                </div>

                <button type="submit">Login</button>
            </form>

            <p>
                Don't have an account?
                <a href="register.jsp">Register here</a>
            </p>
        </div>

        <script src="../assets/js/auth.js"></script>
    </body>
</html>
