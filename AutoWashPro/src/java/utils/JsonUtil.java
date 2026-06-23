/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dto.ApiResponse;
import java.io.BufferedReader;
import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author NQ9
 */
public class JsonUtil {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static <T> T readJson(HttpServletRequest request, Class<T> clazz) throws IOException {
        StringBuilder jsonBuilder = new StringBuilder();
        String line;

        BufferedReader reader = request.getReader();
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }

        return gson.fromJson(jsonBuilder.toString(), clazz);
    }

    public static void writeJson(HttpServletResponse response, Object object) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(object));
    }

    public static void writeSuccess(HttpServletResponse response, String message, Object data) throws IOException {
        writeJson(response, ApiResponse.success(message, data));
    }

    public static void writeError(HttpServletResponse response, String message) throws IOException {
        writeJson(response, ApiResponse.error(message));
    }
}
