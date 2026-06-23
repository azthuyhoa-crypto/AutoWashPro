/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package api.customer;

import dto.CustomerHomeResponseDto;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import service.customer.CustomerHomeService;
import utils.JsonUtil;

/**
 *
 * @author NQ9
 */
@WebServlet(name = "CustomerHomeApiServlet", urlPatterns = {"/api/customer/home"})
public class CustomerHomeApiServlet extends HttpServlet {

    private final CustomerHomeService customerHomeService = new CustomerHomeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int customerId = getCurrentUserId(request);

            CustomerHomeResponseDto homeData = customerHomeService.getCustomerHome(customerId);

            JsonUtil.writeSuccess(response, "Customer home loaded successfully", homeData);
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
}