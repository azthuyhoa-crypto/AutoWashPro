<%-- 
    Document   : vehicle-management
    Created on : May 25, 2026, 2:51:03 PM
    Author     : NQ9
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>AutoWash Pro - Vehicle Management</title>
        <link rel="stylesheet" href="../assets/css/iter1.css">
    </head>
    <body>
        <div class="container">
            <h1>Vehicle Management</h1>

            <div class="nav">
                <a href="customer-home.jsp">Home</a>
                <a href="vehicle-management.jsp">Vehicle Management</a>
                <a href="#" id="logoutLink">Logout</a>
            </div>

            <div id="messageBox" class="message"></div>

            <h2 id="formTitle">Add Vehicle</h2>

            <form id="vehicleForm">
                <input type="hidden" id="vehicleId">

                <div class="form-grid">
                    <div class="form-group">
                        <label>License Plate</label>
                        <input type="text" id="licensePlate" required>
                    </div>

                    <div class="form-group">
                        <label>Vehicle Type</label>
                        <select id="vehicleType" required>
                            <option value="">-- Select type --</option>
                            <option value="Sedan">Sedan</option>
                            <option value="SUV">SUV</option>
                            <option value="Motorbike">Motorbike</option>
                            <option value="Truck">Truck</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Brand</label>
                        <input type="text" id="brand">
                    </div>

                    <div class="form-group">
                        <label>Model</label>
                        <input type="text" id="model">
                    </div>

                    <div class="form-group">
                        <label>Color</label>
                        <input type="text" id="color">
                    </div>
                </div>

                <button type="submit">Save Vehicle</button>
                <button type="button" class="secondary" id="resetButton">Reset</button>
            </form>

            <h2>My Vehicles</h2>

            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>License Plate</th>
                            <th>Type</th>
                            <th>Brand</th>
                            <th>Model</th>
                            <th>Color</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody id="vehicleTableBody"></tbody>
                </table>
            </div>
        </div>

        <script src="../assets/js/vehicle.js"></script>
    </body>
</html>
