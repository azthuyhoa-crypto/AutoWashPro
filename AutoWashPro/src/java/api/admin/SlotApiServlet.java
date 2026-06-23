/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package api.admin;

import dto.SlotRequestDto;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Slot;
import service.admin.SlotScheduleService;
import utils.JsonUtil;

/**
 *
 * @author NQ9
 */
@WebServlet(name = "SlotApiServlet", urlPatterns = {"/api/admin/slots"})
public class SlotApiServlet extends HttpServlet {

    private final SlotScheduleService slotScheduleService = new SlotScheduleService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Slot> slots = slotScheduleService.getAllSlots();

            JsonUtil.writeSuccess(response, "Slots loaded successfully", slots);
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            SlotRequestDto slotRequest = JsonUtil.readJson(request, SlotRequestDto.class);

            slotScheduleService.addSlot(slotRequest);

            List<Slot> slots = slotScheduleService.getAllSlots();

            JsonUtil.writeSuccess(response, "Slot added successfully", slots);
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
            int slotId = getIdParameter(request);

            SlotRequestDto slotRequest = JsonUtil.readJson(request, SlotRequestDto.class);

            slotScheduleService.updateSlot(slotId, slotRequest);

            List<Slot> slots = slotScheduleService.getAllSlots();

            JsonUtil.writeSuccess(response, "Slot updated successfully", slots);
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
            int slotId = getIdParameter(request);

            slotScheduleService.deleteSlot(slotId);

            List<Slot> slots = slotScheduleService.getAllSlots();

            JsonUtil.writeSuccess(response, "Slot deleted successfully", slots);
        } catch (IllegalArgumentException ex) {
            JsonUtil.writeError(response, ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    private int getIdParameter(HttpServletRequest request) {
        String idRaw = request.getParameter("id");

        if (idRaw == null || idRaw.trim().isEmpty()) {
            throw new IllegalArgumentException("Slot ID is required");
        }

        try {
            return Integer.parseInt(idRaw);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Slot ID is invalid");
        }
    }
}