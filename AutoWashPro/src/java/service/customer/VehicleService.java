/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.customer;

import dao.VehicleDAO;
import dto.VehicleRequestDto;
import java.util.List;
import model.Vehicle;
import utils.ValidationUtil;

/**
 *
 * @author NQ9
 */
public class VehicleService {

    private final VehicleDAO vehicleDAO;

    public VehicleService() {
        this.vehicleDAO = new VehicleDAO();
    }

    public List<Vehicle> getMyVehicles(int customerId) throws Exception {
        return vehicleDAO.findActiveVehiclesByCustomerId(customerId);
    }

    public void addVehicle(int customerId, VehicleRequestDto request) throws Exception {
        validateVehicleRequest(request);

        String licensePlate = normalizeLicensePlate(request.getLicensePlate());

        if (vehicleDAO.existsActiveLicensePlate(customerId, licensePlate)) {
            throw new IllegalArgumentException("License plate already exists");
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setCustomerId(customerId);
        vehicle.setLicensePlate(licensePlate);
        vehicle.setVehicleType(request.getVehicleType().trim());
        vehicle.setBrand(trimOrNull(request.getBrand()));
        vehicle.setModel(trimOrNull(request.getModel()));
        vehicle.setColor(trimOrNull(request.getColor()));

        boolean inserted = vehicleDAO.insertVehicle(vehicle);

        if (!inserted) {
            throw new IllegalStateException("Cannot add vehicle");
        }
    }

    public void updateVehicle(int customerId, int vehicleId, VehicleRequestDto request) throws Exception {
        if (vehicleId <= 0) {
            throw new IllegalArgumentException("Vehicle ID is invalid");
        }

        validateVehicleRequest(request);

        Vehicle existingVehicle = vehicleDAO.findByIdAndCustomerId(vehicleId, customerId);

        if (existingVehicle == null) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        String licensePlate = normalizeLicensePlate(request.getLicensePlate());

        if (vehicleDAO.existsActiveLicensePlateForOtherVehicle(customerId, vehicleId, licensePlate)) {
            throw new IllegalArgumentException("License plate already exists");
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId(vehicleId);
        vehicle.setCustomerId(customerId);
        vehicle.setLicensePlate(licensePlate);
        vehicle.setVehicleType(request.getVehicleType().trim());
        vehicle.setBrand(trimOrNull(request.getBrand()));
        vehicle.setModel(trimOrNull(request.getModel()));
        vehicle.setColor(trimOrNull(request.getColor()));

        boolean updated = vehicleDAO.updateVehicle(vehicle);

        if (!updated) {
            throw new IllegalStateException("Cannot update vehicle");
        }
    }

    public void deleteVehicle(int customerId, int vehicleId) throws Exception {
        if (vehicleId <= 0) {
            throw new IllegalArgumentException("Vehicle ID is invalid");
        }

        Vehicle existingVehicle = vehicleDAO.findByIdAndCustomerId(vehicleId, customerId);

        if (existingVehicle == null) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        boolean deleted = vehicleDAO.inactiveVehicle(vehicleId, customerId);

        if (!deleted) {
            throw new IllegalStateException("Cannot delete vehicle");
        }
    }

    private void validateVehicleRequest(VehicleRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        if (ValidationUtil.isBlank(request.getLicensePlate())) {
            throw new IllegalArgumentException("License plate is required");
        }

        if (ValidationUtil.isBlank(request.getVehicleType())) {
            throw new IllegalArgumentException("Vehicle type is required");
        }
    }

    private String normalizeLicensePlate(String licensePlate) {
        return licensePlate.trim().toUpperCase();
    }

    private String trimOrNull(String value) {
        if (ValidationUtil.isBlank(value)) {
            return null;
        }
        return value.trim();
    }
}