package com.petadoption.service;

import com.petadoption.dao.UserDAO;
import com.petadoption.model.User;

import java.util.List;

public class UserService {
    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    public int registerUser(User user) {
        if (user == null) {
            System.err.println("User cannot be null");
            return -1;
        }

        if (!isValidEmail(user.getEmail())) {
            System.err.println("Invalid email format");
            return -1;
        }

        if (userDAO.getByEmail(user.getEmail()) != null) {
            System.err.println("User with this email already exists");
            return -1;
        }

        if (!isValidPhone(user.getPhone())) {
            System.err.println("Invalid phone number format");
            return -1;
        }

        if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
            System.err.println("First name is required");
            return -1;
        }

        if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
            System.err.println("Last name is required");
            return -1;
        }

        return userDAO.insert(user);
    }

    // Alias for servlet usage
    public int addUser(User user) {
        return registerUser(user);
    }

    public boolean updateUser(User user) {
        if (user == null || user.getUserId() <= 0) {
            System.err.println("Invalid user");
            return false;
        }

        User existingUser = userDAO.getById(user.getUserId());
        if (existingUser == null) {
            System.err.println("User not found");
            return false;
        }

        if (!isValidEmail(user.getEmail())) {
            System.err.println("Invalid email format");
            return false;
        }

        if (!isValidPhone(user.getPhone())) {
            System.err.println("Invalid phone number format");
            return false;
        }

        return userDAO.update(user);
    }

    public boolean deleteUser(int userId) {
        if (userId <= 0) {
            System.err.println("Invalid user ID");
            return false;
        }

        User user = userDAO.getById(userId);
        if (user == null) {
            System.err.println("User not found");
            return false;
        }

        return userDAO.delete(userId);
    }

    public User getUserById(int userId) {
        if (userId <= 0) {
            System.err.println("Invalid user ID");
            return null;
        }
        return userDAO.getById(userId);
    }

    public User getUserByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.err.println("Email is required");
            return null;
        }
        return userDAO.getByEmail(email);
    }

    public List<User> getAllUsers() {
        return userDAO.getAll();
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    private boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        String phoneRegex = "^[0-9-]{10,15}$";
        return phone.matches(phoneRegex);
    }
}
