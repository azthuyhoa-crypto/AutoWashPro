<%-- 
    Document   : slot-schedule-management
    Created on : May 25, 2026, 2:56:27 PM
    Author     : NQ9
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Slot Schedule Management - AutoWash Pro</title>
        <link rel="stylesheet" href="../assets/css/iter1.css">
    </head>
    <body>
        <div class="container">
            <h1>Slot / Schedule Management</h1>

            <div class="nav">
                <a href="service-package-management.jsp">Service Packages</a>
                <a href="slot-schedule-management.jsp">Slot Schedule</a>
                <a href="#" id="logoutLink">Logout</a>
            </div>

            <div id="messageBox" class="message"></div>

            <h2 id="formTitle">Add Slot</h2>

            <form id="slotForm">
                <input type="hidden" id="slotId">

                <div class="form-grid">
                    <div class="form-group">
                        <label>Slot Date</label>
                        <input type="date" id="slotDate" required>
                    </div>

                    <div class="form-group">
                        <label>Start Time</label>
                        <input type="time" id="startTime" required>
                    </div>

                    <div class="form-group">
                        <label>End Time</label>
                        <input type="time" id="endTime" required>
                    </div>

                    <div class="form-group">
                        <label>Capacity</label>
                        <input type="number" id="capacity" required>
                    </div>

                    <div class="form-group">
                        <label>Status</label>
                        <select id="status">
                            <option value="ACTIVE">ACTIVE</option>
                            <option value="INACTIVE">INACTIVE</option>
                        </select>
                    </div>
                </div>

                <button type="submit">Save Slot</button>
                <button type="button" class="secondary" id="resetButton">Reset</button>
            </form>

            <h2>Slots</h2>

            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Date</th>
                            <th>Start</th>
                            <th>End</th>
                            <th>Capacity</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody id="slotTableBody"></tbody>
                </table>
            </div>
        </div>

        <script src="../assets/js/slot.js"></script>
    </body>
</html>
