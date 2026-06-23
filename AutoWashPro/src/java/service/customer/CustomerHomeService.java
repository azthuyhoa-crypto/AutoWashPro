/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.customer;

import dao.ServicePackageDAO;
import dao.UserDao;
import dao.VehicleDAO;
import dto.CustomerHomeResponseDto;
import java.util.List;
import model.ServicePackage;

/**
 *
 * @author NQ9
 */
public class CustomerHomeService {

    private final UserDao userDAO;
    private final VehicleDAO vehicleDAO;
    private final ServicePackageDAO servicePackageDAO;

    public CustomerHomeService() {
        this.userDAO = new UserDao();
        this.vehicleDAO = new VehicleDAO();
        this.servicePackageDAO = new ServicePackageDAO();
    }

    public CustomerHomeResponseDto getCustomerHome(int customerId) throws Exception {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Customer ID is invalid");
        }

        String fullName = userDAO.getFullNameById(customerId);

        if (fullName == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        int vehicleCount = vehicleDAO.countActiveVehiclesByCustomerId(customerId);
        List<ServicePackage> activeServices = servicePackageDAO.findActiveServicePackages();

        return new CustomerHomeResponseDto(fullName, vehicleCount, activeServices);
    }
}