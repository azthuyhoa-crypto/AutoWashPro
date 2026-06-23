/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.admin;

import dao.ServicePackageDAO;
import dto.ServicePackageRequestDto;
import java.math.BigDecimal;
import java.util.List;
import model.ServicePackage;
import utils.ValidationUtil;

/**
 *
 * @author NQ9
 */
public class ServicePackageService {

    private final ServicePackageDAO servicePackageDAO;

    public ServicePackageService() {
        this.servicePackageDAO = new ServicePackageDAO();
    }

    public List<ServicePackage> getAllServices() throws Exception {
        return servicePackageDAO.findAllServicePackages();
    }

    public void addService(ServicePackageRequestDto request) throws Exception {
        validateServiceRequest(request);

        String serviceCode = normalizeServiceCode(request.getServiceCode());

        if (servicePackageDAO.existsByServiceCode(serviceCode)) {
            throw new IllegalArgumentException("Service code already exists");
        }

        ServicePackage servicePackage = new ServicePackage();
        servicePackage.setServiceCode(serviceCode);
        servicePackage.setServiceName(request.getServiceName().trim());
        servicePackage.setDescription(trimOrNull(request.getDescription()));
        servicePackage.setPrice(request.getPrice());
        servicePackage.setDurationMinutes(request.getDurationMinutes());
        servicePackage.setStatus(normalizeStatus(request.getStatus()));

        boolean inserted = servicePackageDAO.insertServicePackage(servicePackage);

        if (!inserted) {
            throw new IllegalStateException("Cannot add service package");
        }
    }

    public void updateService(int serviceId, ServicePackageRequestDto request) throws Exception {
        if (serviceId <= 0) {
            throw new IllegalArgumentException("Service ID is invalid");
        }

        validateServiceRequest(request);

        ServicePackage existingService = servicePackageDAO.findById(serviceId);

        if (existingService == null) {
            throw new IllegalArgumentException("Service package not found");
        }

        String serviceCode = normalizeServiceCode(request.getServiceCode());

        if (servicePackageDAO.existsByServiceCodeForOtherService(serviceId, serviceCode)) {
            throw new IllegalArgumentException("Service code already exists");
        }

        ServicePackage servicePackage = new ServicePackage();
        servicePackage.setServiceId(serviceId);
        servicePackage.setServiceCode(serviceCode);
        servicePackage.setServiceName(request.getServiceName().trim());
        servicePackage.setDescription(trimOrNull(request.getDescription()));
        servicePackage.setPrice(request.getPrice());
        servicePackage.setDurationMinutes(request.getDurationMinutes());
        servicePackage.setStatus(normalizeStatus(request.getStatus()));

        boolean updated = servicePackageDAO.updateServicePackage(servicePackage);

        if (!updated) {
            throw new IllegalStateException("Cannot update service package");
        }
    }

    public void deleteService(int serviceId) throws Exception {
        if (serviceId <= 0) {
            throw new IllegalArgumentException("Service ID is invalid");
        }

        ServicePackage existingService = servicePackageDAO.findById(serviceId);

        if (existingService == null) {
            throw new IllegalArgumentException("Service package not found");
        }

        boolean deleted = servicePackageDAO.inactiveServicePackage(serviceId);

        if (!deleted) {
            throw new IllegalStateException("Cannot delete service package");
        }
    }

    private void validateServiceRequest(ServicePackageRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        if (ValidationUtil.isBlank(request.getServiceCode())) {
            throw new IllegalArgumentException("Service code is required");
        }

        if (ValidationUtil.isBlank(request.getServiceName())) {
            throw new IllegalArgumentException("Service name is required");
        }

        if (request.getPrice() == null) {
            throw new IllegalArgumentException("Price is required");
        }

        if (request.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be greater than or equal to 0");
        }

        if (request.getDurationMinutes() <= 0) {
            throw new IllegalArgumentException("Duration minutes must be greater than 0");
        }

        String status = normalizeStatus(request.getStatus());

        if (!"ACTIVE".equals(status) && !"INACTIVE".equals(status)) {
            throw new IllegalArgumentException("Status must be ACTIVE or INACTIVE");
        }
    }

    private String normalizeServiceCode(String serviceCode) {
        return serviceCode.trim().toUpperCase();
    }

    private String normalizeStatus(String status) {
        if (ValidationUtil.isBlank(status)) {
            return "ACTIVE";
        }
        return status.trim().toUpperCase();
    }

    private String trimOrNull(String value) {
        if (ValidationUtil.isBlank(value)) {
            return null;
        }
        return value.trim();
    }
}
