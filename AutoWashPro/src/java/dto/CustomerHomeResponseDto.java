/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.util.List;
import model.ServicePackage;

/**
 *
 * @author NQ9
 * 
 * API /api/customer/home sẽ trả:
 * {
  "success": true,
  "message": "Customer home loaded",
  "data": {
    "fullName": "Nguyen Van An",
    "vehicleCount": 2,
    "activeServices": []
  }
}
 */
public class CustomerHomeResponseDto {
     private String fullName;
    private int vehicleCount;
    private List<ServicePackage> activeServices;

    public CustomerHomeResponseDto() {
    }

    public CustomerHomeResponseDto(String fullName, int vehicleCount, List<ServicePackage> activeServices) {
        this.fullName = fullName;
        this.vehicleCount = vehicleCount;
        this.activeServices = activeServices;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getVehicleCount() {
        return vehicleCount;
    }

    public void setVehicleCount(int vehicleCount) {
        this.vehicleCount = vehicleCount;
    }

    public List<ServicePackage> getActiveServices() {
        return activeServices;
    }

    public void setActiveServices(List<ServicePackage> activeServices) {
        this.activeServices = activeServices;
    }
}
