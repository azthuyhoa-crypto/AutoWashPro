/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

/**
 *
 * @author NQ9
 */
public class ApiResponse<T> {
    private boolean success;
    private String mess;
    private T data;
    
    public ApiResponse(){
        
    }

    public ApiResponse(boolean success, String mess, T data) {
        this.success = success;
        this.mess = mess;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMess() {
        return mess;
    }

    public void setMess(String mess) {
        this.mess = mess;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
    
    public static <T> ApiResponse<T> success(String mess, T data){
        return new ApiResponse<T>(true, mess, data);
    }
    
     public static <T> ApiResponse<T> error(String mess){
        return new ApiResponse<T>(false, mess, null);
    }
}
