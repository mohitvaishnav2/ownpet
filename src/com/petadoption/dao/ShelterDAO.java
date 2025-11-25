package com.petadoption.dao;

import com.petadoption.model.Shelter;
import com.petadoption.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShelterDAO {

    public int insert(Shelter shelter) {
        String sql = "INSERT INTO shelters (name, address, city, state, zip_code, phone, email, capacity) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, shelter.getName());
            pstmt.setString(2, shelter.getAddress());
            pstmt.setString(3, shelter.getCity());
            pstmt.setString(4, shelter.getState());
            pstmt.setString(5, shelter.getZipCode());
            pstmt.setString(6, shelter.getPhone());
            pstmt.setString(7, shelter.getEmail());
            pstmt.setInt(8, shelter.getCapacity());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error inserting shelter: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Shelter shelter) {
        String sql = "UPDATE shelters SET name = ?, address = ?, city = ?, state = ?, zip_code = ?, phone = ?, email = ?, capacity = ? WHERE shelter_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, shelter.getName());
            pstmt.setString(2, shelter.getAddress());
            pstmt.setString(3, shelter.getCity());
            pstmt.setString(4, shelter.getState());
            pstmt.setString(5, shelter.getZipCode());
            pstmt.setString(6, shelter.getPhone());
            pstmt.setString(7, shelter.getEmail());
            pstmt.setInt(8, shelter.getCapacity());
            pstmt.setInt(9, shelter.getShelterId());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating shelter: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int shelterId) {
        String sql = "DELETE FROM shelters WHERE shelter_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, shelterId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting shelter: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public Shelter getById(int shelterId) {
        String sql = "SELECT * FROM shelters WHERE shelter_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, shelterId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractShelterFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting shelter by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public List<Shelter> getAll() {
        List<Shelter> shelters = new ArrayList<>();
        String sql = "SELECT * FROM shelters ORDER BY registration_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                shelters.add(extractShelterFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all shelters: " + e.getMessage());
            e.printStackTrace();
        }
        return shelters;
    }

    public Shelter getByEmail(String email) {
        String sql = "SELECT * FROM shelters WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractShelterFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting shelter by email: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public List<Shelter> getByCity(String city) {
        List<Shelter> shelters = new ArrayList<>();
        String sql = "SELECT * FROM shelters WHERE city = ? ORDER BY name";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, city);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    shelters.add(extractShelterFromResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting shelters by city: " + e.getMessage());
            e.printStackTrace();
        }
        return shelters;
    }

    private Shelter extractShelterFromResultSet(ResultSet rs) throws SQLException {
        Shelter shelter = new Shelter();
        shelter.setShelterId(rs.getInt("shelter_id"));
        shelter.setName(rs.getString("name"));
        shelter.setAddress(rs.getString("address"));
        shelter.setCity(rs.getString("city"));
        shelter.setState(rs.getString("state"));
        shelter.setZipCode(rs.getString("zip_code"));
        shelter.setPhone(rs.getString("phone"));
        shelter.setEmail(rs.getString("email"));
        shelter.setCapacity(rs.getInt("capacity"));
        shelter.setRegistrationDate(rs.getTimestamp("registration_date"));
        return shelter;
    }
}
