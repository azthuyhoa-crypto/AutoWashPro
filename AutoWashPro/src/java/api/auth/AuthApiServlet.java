/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package api.auth;

import dto.LoginRequestDto;
import dto.RegisterRequestDto;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;
import service.auth.AuthService;
import utils.JsonUtil;

/**
 *
 * @author NQ9
 */
@WebServlet(name = "AuthApiServlet", urlPatterns = {
    "/api/auth/register",
    "/api/auth/login",
    "/api/auth/me"
})
public class AuthApiServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    private final AuthService authService = new AuthService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        try {
            if ("/api/auth/register".equals(path)) {
                handleRegister(request, response);
            } else if ("/api/auth/login".equals(path)) {
                handleLogin(request, response);
            } else {
                JsonUtil.writeError(response, "API endpoint not found");
            }
        } catch (IllegalArgumentException ex) {
            JsonUtil.writeError(response, ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        try {
            if ("/api/auth/me".equals(path)) {
                handleCurrentUser(request, response);
            } else {
                JsonUtil.writeError(response, "API endpoint not found");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JsonUtil.writeError(response, "System error: " + ex.getMessage());
        }
    }

    private void handleRegister(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        RegisterRequestDto registerRequest = JsonUtil.readJson(request, RegisterRequestDto.class);
        User createdUser = authService.register(registerRequest);

        Map<String, Object> data = buildSafeUserData(createdUser);

        JsonUtil.writeSuccess(response, "Register successfully", data);
    }

    private void handleLogin(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        LoginRequestDto loginRequest = JsonUtil.readJson(request, LoginRequestDto.class);
        User user = authService.login(loginRequest);

        HttpSession session = request.getSession(true);
        session.setAttribute("userId", user.getUserId());
        session.setAttribute("fullName", user.getFullName());
        session.setAttribute("roleCode", user.getRoleCode());
        session.setAttribute("email", user.getEmail());
        session.setAttribute("phoneNumber", user.getPhoneNumber());

        Map<String, Object> data = buildSafeUserData(user);

        JsonUtil.writeSuccess(response, "Login successfully", data);
    }

    private void handleCurrentUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            JsonUtil.writeError(response, "Not logged in");
            return;
        }

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("userId", session.getAttribute("userId"));
        data.put("fullName", session.getAttribute("fullName"));
        data.put("roleCode", session.getAttribute("roleCode"));
        data.put("email", session.getAttribute("email"));
        data.put("phoneNumber", session.getAttribute("phoneNumber"));

        JsonUtil.writeSuccess(response, "Current user loaded", data);
    }

    private Map<String, Object> buildSafeUserData(User user) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("userId", user.getUserId());
        data.put("fullName", user.getFullName());
        data.put("email", user.getEmail());
        data.put("phoneNumber", user.getPhoneNumber());
        data.put("roleCode", user.getRoleCode());
        data.put("status", user.getStatus());
        return data;
    }
    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
