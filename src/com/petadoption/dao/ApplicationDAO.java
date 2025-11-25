package com.petadoption.dao;

import com.petadoption.model.Application;
import com.petadoption.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    public int insert(Application application) {
        String sql = "INSERT INTO applications (user_id, pet_id, status, message) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, application.getUserId());
            pstmt.setInt(2, application.getPetId());
            pstmt.setString(3, application.getStatus());
            pstmt.setString(4, application.getMessage());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error inserting application: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Application application) {
        String sql = "UPDATE applications SET user_id = ?, pet_id = ?, status = ?, message = ? WHERE application_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, application.getUserId());
            pstmt.setInt(2, application.getPetId());
            pstmt.setString(3, application.getStatus());
            pstmt.setString(4, application.getMessage());
            pstmt.setInt(5, application.getApplicationId());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating application: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int applicationId) {
        String sql = "DELETE FROM applications WHERE application_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, applicationId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting application: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public Application getById(int applicationId) {
        String sql = "SELECT * FROM applications WHERE application_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, applicationId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractApplicationFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting application by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public List<Application> getAll() {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications ORDER BY application_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                applications.add(extractApplicationFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all applications: " + e.getMessage());
            e.printStackTrace();
        }
        return applications;
    }

    public List<Application> getByUser(int userId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications WHERE user_id = ? ORDER BY application_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    applications.add(extractApplicationFromResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting applications by user: " + e.getMessage());
            e.printStackTrace();
        }
        return applications;
    }

    public List<Application> getByPet(int petId) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications WHERE pet_id = ? ORDER BY application_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, petId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    applications.add(extractApplicationFromResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting applications by pet: " + e.getMessage());
            e.printStackTrace();
        }
        return applications;
    }

    public List<Application> getByStatus(String status) {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications WHERE status = ? ORDER BY application_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    applications.add(extractApplicationFromResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting applications by status: " + e.getMessage());
            e.printStackTrace();
        }
        return applications;
    }

    public boolean updateStatus(int applicationId, String status) {
        String sql = "UPDATE applications SET status = ?, reviewed_date = CURRENT_TIMESTAMP WHERE application_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, applicationId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating application status: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    private Application extractApplicationFromResultSet(ResultSet rs) throws SQLException {
        Application application = new Application();
        application.setApplicationId(rs.getInt("application_id"));
        application.setUserId(rs.getInt("user_id"));
        application.setPetId(rs.getInt("pet_id"));
        application.setApplicationDate(rs.getTimestamp("application_date"));
        application.setStatus(rs.getString("status"));
        application.setMessage(rs.getString("message"));
        application.setReviewedDate(rs.getTimestamp("reviewed_date"));
        return application;
    }
}
