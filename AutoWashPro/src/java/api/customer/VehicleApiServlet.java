/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package api.customer;

import dto.VehicleRequestDto;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Vehicle;
import service.customer.VehicleService;
import utils.JsonUtil;

/**
 *
 * @author NQ9
 */
@WebServlet(name = "VehicleApiServlet", urlPatterns = {"/api/customer/vehicles"})
public class VehicleApiServlet extends HttpServlet {

    private final VehicleService vehicleService = new VehicleService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int customerId = getCurrentUserId(request);

            List<Vehicle> vehicles = vehicleService.getMyVehicles(customerId);

            JsonUtil.writeSuccess(response, "Vehicles loaded successfully", vehicles);
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int customerId = getCurrentUserId(request);

            VehicleRequestDto vehicleRequest = JsonUtil.readJson(request, VehicleRequestDto.class);

            vehicleService.addVehicle(customerId, vehicleRequest);

            List<Vehicle> vehicles = vehicleService.getMyVehicles(customerId);

            JsonUtil.writeSuccess(response, "Vehicle added successfully", vehicles);
        } catch (IllegalArgumentException ex) {
            JsonUtil.writeError(response, ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int customerId = getCurrentUserId(request);
            int vehicleId = getIdParameter(request);

            VehicleRequestDto vehicleRequest = JsonUtil.readJson(request, VehicleRequestDto.class);

            vehicleService.updateVehicle(customerId, vehicleId, vehicleRequest);

            List<Vehicle> vehicles = vehicleService.getMyVehicles(customerId);

            JsonUtil.writeSuccess(response, "Vehicle updated successfully", vehicles);
        } catch (IllegalArgumentException ex) {
            JsonUtil.writeError(response, ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int customerId = getCurrentUserId(request);
            int vehicleId = getIdParameter(request);

            vehicleService.deleteVehicle(customerId, vehicleId);

            List<Vehicle> vehicles = vehicleService.getMyVehicles(customerId);

            JsonUtil.writeSuccess(response, "Vehicle deleted successfully", vehicles);
        } catch (IllegalArgumentException ex) {
            JsonUtil.writeError(response, ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    private int getCurrentUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            throw new IllegalArgumentException("Not logged in");
        }

        Object userIdObj = session.getAttribute("userId");

        if (userIdObj instanceof Integer) {
            return (Integer) userIdObj;
        }

        return Integer.parseInt(String.valueOf(userIdObj));
    }

    private int getIdParameter(HttpServletRequest request) {
        String idRaw = request.getParameter("id");

        if (idRaw == null || idRaw.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle ID is required");
        }

        try {
            return Integer.parseInt(idRaw);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Vehicle ID is invalid");
        }
    }
}