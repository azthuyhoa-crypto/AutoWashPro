/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.auth;

import dao.RoleDao;
import dao.UserDao;
import dto.LoginRequestDto;
import dto.RegisterRequestDto;
import model.Role;
import model.User;
import utils.PasswordUtil;
import utils.ValidationUtil;

/**
 *
 * @author NQ9
 */
public class AuthService {

    private final UserDao userDao;
    private final RoleDao roleDao;

    public AuthService() {
        this.userDao = new UserDao();
        this.roleDao = new RoleDao();
    }

    public User register(RegisterRequestDto request) throws Exception {
        validateRegisterRequest(request);

        if (userDao.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        if (userDao.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number already exists");
        }

        Role customerRole = roleDao.findByRoleCode("CUSTOMER");
        if (customerRole == null) {
            throw new IllegalStateException("Customer role not found");
        }

        User user = new User();
        user.setRoleId(customerRole.getRoleId());
        user.setRoleCode(customerRole.getRoleCode());
        user.setFullName(request.getFullName().trim());
        user.setEmail(request.getEmail().trim());
        user.setPhoneNumber(request.getPhoneNumber().trim());
        user.setPasswordHash(PasswordUtil.hashPassword(request.getPassword()));
        user.setStatus("ACTIVE");

        boolean inserted = userDao.insertUser(user);
        if (!inserted) {
            throw new IllegalStateException("Cannot create user account");
        }

        return userDao.findByEmailOrPhone(request.getEmail());
    }

    public User login(LoginRequestDto request) throws Exception {
        validateLoginRequest(request);

        User user = userDao.findByEmailOrPhone(request.getEmailOrPhone().trim());

        if (user == null) {
            throw new IllegalArgumentException("Invalid email/phone or password");
        }

        if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
            throw new IllegalArgumentException("Account is not active");
        }

        if (!PasswordUtil.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid email/phone or password");
        }

        return user;
    }

    private void validateLoginRequest(LoginRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        if (ValidationUtil.isBlank(request.getEmailOrPhone())) {
            throw new IllegalArgumentException("Email or phone is required");
        }

        if (ValidationUtil.isBlank(request.getPassword())) {
            throw new IllegalArgumentException("Password is required");
        }
    }

    private void validateRegisterRequest(RegisterRequestDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }

        if (ValidationUtil.isBlank(request.getFullName())) {
            throw new IllegalArgumentException("Full name is required");
        }

        if (ValidationUtil.isBlank(request.getEmail())) {
            throw new IllegalArgumentException("Email is required");
        }

        if (!ValidationUtil.isValidEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email format is invalid");
        }

        if (ValidationUtil.isBlank(request.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number is required");
        }

        if (!ValidationUtil.isValidPhone(request.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number format is invalid");
        }

        if (ValidationUtil.isBlank(request.getPassword())) {
            throw new IllegalArgumentException("Password is required");
        }

        if (ValidationUtil.isBlank(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Confirm password is required");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and confirm password do not match");
        }
    }

}
