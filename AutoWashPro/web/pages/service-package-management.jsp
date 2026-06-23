<%-- 
    Document   : service-package-management
    Created on : May 25, 2026, 2:55:42 PM
    Author     : NQ9
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>AutoWash Pro - packet Management</title>
        <link rel="stylesheet" href="../assets/css/iter1.css">
    </head>
    <body>
        <div class="container">
            <h1>Service Package Management</h1>

            <div class="nav">
                <a href="service-package-management.jsp">Service Packages</a>
                <a href="slot-schedule-management.jsp">Slot Schedule</a>
                <a href="#" id="logoutLink">Logout</a>
            </div>

            <div id="messageBox" class="message"></div>

            <h2 id="formTitle">Add Service Package</h2>

            <form id="serviceForm">
                <input type="hidden" id="serviceId">

                <div class="form-grid">
                    <div class="form-group">
                        <label>Service Code</label>
                        <input type="text" id="serviceCode" required>
                    </div>

                    <div class="form-group">
                        <label>Service Name</label>
                        <input type="text" id="serviceName" required>
                    </div>

                    <div class="form-group">
                        <label>Price</label>
                        <input type="number" id="price" required>
                    </div>

                    <div class="form-group">
                        <label>Duration Minutes</label>
                        <input type="number" id="durationMinutes" required>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select id="status">
                            <option value="ACTIVE">ACTIVE</option>
                            <option value="INACTIVE">INACTIVE</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Description</label>
                        <textarea id="description"></textarea>
                    </div>
                </div>

                <button type="submit">Save Service</button>
                <button type="button" class="secondary" id="resetButton">Reset</button>
            </form>

            <h2>Service Packages</h2>

            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Code</th>
                            <th>Name</th>
                            <th>Price</th>
                            <th>Duration</th>
                            <th>Status</th>
                            <th>Description</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody id="serviceTableBody"></tbody>
                </table>
            </div>
        </div>

        <script src="../assets/js/service-package.js"></script>
    </body>
</html>
 