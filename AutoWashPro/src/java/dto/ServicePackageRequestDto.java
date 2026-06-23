/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.math.BigDecimal;

/**
 *
 * @author NQ9
 * 
 * Frontend gửi:
{
  "serviceCode": "BASIC_WASH",
  "serviceName": "Basic Wash",
  "description": "Rua ngoai co ban",
  "price": 80000,
  "durationMinutes": 30,
  "status": "ACTIVE"
}
 */
public class ServicePackageRequestDto {
    private String serviceCode;
    private String serviceName;
    private String description;
    private BigDecimal price;
    private int durationMinutes;
    private String status;

    public ServicePackageRequestDto() {
    }

    public ServicePackageRequestDto(String serviceCode, String serviceName, String description,
                                    BigDecimal price, int durationMinutes, String status) {
        this.serviceCode = serviceCode;
        this.serviceName = serviceName;
        this.description = description;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
