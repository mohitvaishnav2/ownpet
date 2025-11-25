package com.petadoption.dao;

import com.petadoption.model.Pet;
import com.petadoption.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetDAO {

    public int insert(Pet pet) {
        String sql = "INSERT INTO pets (name, species, breed, age, gender, size, color, description, adoption_status, shelter_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, pet.getName());
            pstmt.setString(2, pet.getSpecies());
            pstmt.setString(3, pet.getBreed());
            pstmt.setInt(4, pet.getAge());
            pstmt.setString(5, pet.getGender());
            pstmt.setString(6, pet.getSize());
            pstmt.setString(7, pet.getColor());
            pstmt.setString(8, pet.getDescription());
            pstmt.setString(9, pet.getAdoptionStatus());
            pstmt.setInt(10, pet.getShelterId());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error inserting pet: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Pet pet) {
        String sql = "UPDATE pets SET name = ?, species = ?, breed = ?, age = ?, gender = ?, size = ?, color = ?, description = ?, adoption_status = ?, shelter_id = ? WHERE pet_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, pet.getName());
            pstmt.setString(2, pet.getSpecies());
            pstmt.setString(3, pet.getBreed());
            pstmt.setInt(4, pet.getAge());
            pstmt.setString(5, pet.getGender());
            pstmt.setString(6, pet.getSize());
            pstmt.setString(7, pet.getColor());
            pstmt.setString(8, pet.getDescription());
            pstmt.setString(9, pet.getAdoptionStatus());
            pstmt.setInt(10, pet.getShelterId());
            pstmt.setInt(11, pet.getPetId());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating pet: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int petId) {
        String sql = "DELETE FROM pets WHERE pet_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, petId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting pet: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public Pet getById(int petId) {
        String sql = "SELECT * FROM pets WHERE pet_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, petId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractPetFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting pet by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public List<Pet> getAll() {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM pets ORDER BY date_added DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                pets.add(extractPetFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all pets: " + e.getMessage());
            e.printStackTrace();
        }
        return pets;
    }

    public List<Pet> getByStatus(String status) {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM pets WHERE adoption_status = ? ORDER BY date_added DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    pets.add(extractPetFromResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting pets by status: " + e.getMessage());
            e.printStackTrace();
        }
        return pets;
    }

    public List<Pet> getByShelter(int shelterId) {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM pets WHERE shelter_id = ? ORDER BY date_added DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, shelterId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    pets.add(extractPetFromResultSet(rs));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting pets by shelter: " + e.getMessage());
            e.printStackTrace();
        }
        return pets;
    }

    public boolean updateAdoptionStatus(int petId, String status) {
        String sql = "UPDATE pets SET adoption_status = ? WHERE pet_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, petId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating pet adoption status: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    private Pet extractPetFromResultSet(ResultSet rs) throws SQLException {
        Pet pet = new Pet();
        pet.setPetId(rs.getInt("pet_id"));
        pet.setName(rs.getString("name"));
        pet.setSpecies(rs.getString("species"));
        pet.setBreed(rs.getString("breed"));
        pet.setAge(rs.getInt("age"));
        pet.setGender(rs.getString("gender"));
        pet.setSize(rs.getString("size"));
        pet.setColor(rs.getString("color"));
        pet.setDescription(rs.getString("description"));
        pet.setAdoptionStatus(rs.getString("adoption_status"));
        pet.setShelterId(rs.getInt("shelter_id"));
        pet.setDateAdded(rs.getTimestamp("date_added"));
        return pet;
    }
}
