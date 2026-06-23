/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

/**
 *
 * @author NQ9
 * 
 * {
  "slotDate": "2026-05-30",
  "startTime": "08:00",
  "endTime": "09:00",
  "capacity": 3,
  "status": "ACTIVE"
}
 */
public class SlotRequestDto {
     private String slotDate;
    private String startTime; 
    private String endTime;
    private int capacity;
    private String status;
    /*
    Ở DTO, mình để slotDate, startTime, endTime là String cho dễ nhận JSON từ frontend. 
    Sau này trong Service sẽ convert sang LocalDate và LocalTime.
    */

    public SlotRequestDto() {
    }

    public SlotRequestDto(String slotDate, String startTime, String endTime,
                          int capacity, String status) {
        this.slotDate = slotDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
        this.status = status;
    }

    public String getSlotDate() {
        return slotDate;
    }

    public void setSlotDate(String slotDate) {
        this.slotDate = slotDate;
    }

    public String getStartTime() {
        return startTime;
    }
    
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    
    public String getEndTime() {
        return endTime;
    }
    
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}
