/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import utils.JsonUtil;

/**
 *
 * @author NQ9
 */

@WebFilter(filterName = "AuthorizationFilter", urlPatterns = {
    "/api/customer/*",
    "/api/admin/*",
    "/api/staff/*",
    "/api/manager/*"
})
public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No initialization needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        HttpSession session = httpRequest.getSession(false);

        if (session == null || session.getAttribute("roleCode") == null) {
            JsonUtil.writeError(httpResponse, "Not logged in");
            return;
        }

        String roleCode = String.valueOf(session.getAttribute("roleCode"));
        String path = httpRequest.getRequestURI();

        String requiredRole = getRequiredRole(path);

        if (requiredRole == null) {
            JsonUtil.writeError(httpResponse, "Protected API role is not configured");
            return;
        }

        if (!requiredRole.equalsIgnoreCase(roleCode)) {
            JsonUtil.writeError(httpResponse, "Access denied");
            return;
        }

        chain.doFilter(request, response);
    }

    private String getRequiredRole(String path) {
        if (path.contains("/api/customer/")) {
            return "CUSTOMER";
        }

        if (path.contains("/api/admin/")) {
            return "ADMIN";
        }

        if (path.contains("/api/staff/")) {
            return "STAFF";
        }

        if (path.contains("/api/manager/")) {
            return "MANAGER";
        }

        return null;
    }

    @Override
    public void destroy() {
        // No resource to destroy
    }
}
