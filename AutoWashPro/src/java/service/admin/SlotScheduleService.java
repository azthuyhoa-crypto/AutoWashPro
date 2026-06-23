/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.admin;

import dao.SlotDAO;
import dto.SlotRequestDto;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import model.Slot;
import utils.ValidationUtil;

/**
 *
 * @author NQ9
 */
public class SlotScheduleService {

    private final SlotDAO slotDAO;

    public SlotScheduleService() {
        this.slotDAO = new SlotDAO();
    }

    public List<Slot> getAllSlots() throws Exception {
        return slotDAO.findAllSlots();
    }

    public void addSlot(SlotRequestDto request) throws Exception {
        Slot slot = buildAndValidateSlot(request);

        if (slotDAO.existsSameSlot(slot)) {
            throw new IllegalArgumentException("Slot already exists");
        }

        boolean inserted = slotDAO.insertSlot(slot);

        if (!inserted) {
            throw new IllegalStateException("Cannot add slot");
        }
    }

    public void updateSlot(int slotId, SlotRequestDto request) throws Exception {
        if (slotId <= 0) {
            throw new IllegalArgumentException("Slot ID is invalid");
        }

        Slot existingSlot = slotDAO.findById(slotId);

        if (existingSlot == null) {
            throw new IllegalArgumentException("Slot not found");
        }

        Slot slot = buildAndValidateSlot(request);
        slot.setSlotId(slotId);

        if (slotDAO.existsSameSlotForOtherSlot(slotId, slot)) {
            throw new IllegalArgumentException("Slot already exists");
        }

        boolean updated = slotDAO.updateSlot(slot);

        if (!updated) {
            throw new IllegalStateException("Cannot update slot");
        }
    }

    public void deleteSlot(int slotId) throws Exception {
        if (slotId <= 0) {
            throw new IllegalArgumentException("Slot ID is invalid");
        }

        Slot existingSlot = slotDAO.findById(slotId);

        if (existingSlot == null) {
            throw new IllegalArgumentException("Slot not found");
        }

        boolean deleted = slotDAO.inactiveSlot(slotId);

        if (!deleted) {
            throw new IllegalStateException("Cannot delete slot");
        }
    }

    private Slot buildAndValidateSlot(SlotRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        if (ValidationUtil.isBlank(request.getSlotDate())) {
            throw new IllegalArgumentException("Slot date is required");
        }

        if (ValidationUtil.isBlank(request.getStartTime())) {
            throw new IllegalArgumentException("Start time is required");
        }

        if (ValidationUtil.isBlank(request.getEndTime())) {
            throw new IllegalArgumentException("End time is required");
        }

        if (request.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }

        LocalDate slotDate;
        LocalTime startTime;
        LocalTime endTime;

        try {
            slotDate = LocalDate.parse(request.getSlotDate());
        } catch (Exception ex) {
            throw new IllegalArgumentException("Slot date format must be yyyy-MM-dd");
        }

        try {
            startTime = LocalTime.parse(normalizeTime(request.getStartTime()));
            endTime = LocalTime.parse(normalizeTime(request.getEndTime()));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Time format must be HH:mm");
        }

        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }

        String status = normalizeStatus(request.getStatus());

        if (!"ACTIVE".equals(status) && !"INACTIVE".equals(status)) {
            throw new IllegalArgumentException("Status must be ACTIVE or INACTIVE");
        }

        Slot slot = new Slot();
        slot.setSlotDate(slotDate);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);
        slot.setCapacity(request.getCapacity());
        slot.setStatus(status);

        return slot;
    }

    private String normalizeTime(String time) {
        String value = time.trim();

        // Allows "08:00" from frontend/Postman.
        if (value.length() == 5) {
            return value;
        }

        // Allows "08:00:00" if accidentally sent.
        if (value.length() == 8) {
            return value.substring(0, 5);
        }

        return value;
    }

    private String normalizeStatus(String status) {
        if (ValidationUtil.isBlank(status)) {
            return "ACTIVE";
        }
        return status.trim().toUpperCase();
    }
}