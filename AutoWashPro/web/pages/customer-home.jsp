<%-- 
    Document   : customer-home
    Created on : May 25, 2026, 2:57:34 PM
    Author     : NQ9
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Customer Home - AutoWash Pro</title>
        <link rel="stylesheet" href="../assets/css/iter1.css">
    </head>
    <body>
        <div class="container">
            <h1>Customer Home</h1>

            <div class="nav">
                <a href="customer-home.jsp">Home</a>
                <a href="vehicle-management.jsp">Vehicle Management</a>
                <a href="#" id="logoutLink">Logout</a>
            </div>

            <div id="messageBox" class="message"></div>

            <div class="card-grid">
                <div class="card">
                    <h3>Customer</h3>
                    <p id="customerName">Loading...</p>
                </div>

                <div class="card">
                    <h3>Active Vehicles</h3>
                    <p id="vehicleCount">0</p>
                </div>

                <div class="card">
                    <h3>Available Services</h3>
                    <p id="serviceCount">0</p>
                </div>
            </div>

            <h2>Active Service Packages</h2>
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>Code</th>
                            <th>Name</th>
                            <th>Price</th>
                            <th>Duration</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody id="serviceTableBody"></tbody>
                </table>
            </div>
        </div>

        <script src="../assets/js/customer-home.js"></script>
    </body>
</html>
