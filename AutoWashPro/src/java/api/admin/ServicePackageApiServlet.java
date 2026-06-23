/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package api.admin;

import dto.ServicePackageRequestDto;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ServicePackage;
import service.admin.ServicePackageService;
import utils.JsonUtil;

/**
 *
 * @author NQ9
 */
@WebServlet(name = "ServicePackageApiServlet", urlPatterns = {"/api/admin/services"})
public class ServicePackageApiServlet extends HttpServlet {

    private final ServicePackageService servicePackageService = new ServicePackageService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<ServicePackage> services = servicePackageService.getAllServices();

            JsonUtil.writeSuccess(response, "Service packages loaded successfully", services);
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            ServicePackageRequestDto serviceRequest =
                    JsonUtil.readJson(request, ServicePackageRequestDto.class);

            servicePackageService.addService(serviceRequest);

            List<ServicePackage> services = servicePackageService.getAllServices();

            JsonUtil.writeSuccess(response, "Service package added successfully", services);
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
            int serviceId = getIdParameter(request);

            ServicePackageRequestDto serviceRequest =
                    JsonUtil.readJson(request, ServicePackageRequestDto.class);

            servicePackageService.updateService(serviceId, serviceRequest);

            List<ServicePackage> services = servicePackageService.getAllServices();

            JsonUtil.writeSuccess(response, "Service package updated successfully", services);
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
            int serviceId = getIdParameter(request);

            servicePackageService.deleteService(serviceId);

            List<ServicePackage> services = servicePackageService.getAllServices();

            JsonUtil.writeSuccess(response, "Service package deleted successfully", services);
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
            throw new IllegalArgumentException("Service ID is required");
        }

        try {
            return Integer.parseInt(idRaw);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Service ID is invalid");
        }
    }
}
