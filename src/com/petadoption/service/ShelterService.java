package com.petadoption.service;

import com.petadoption.dao.ShelterDAO;
import com.petadoption.model.Shelter;

import java.util.List;

public class ShelterService {
    private ShelterDAO shelterDAO;

    public ShelterService() {
        this.shelterDAO = new ShelterDAO();
    }

    public int addShelter(Shelter shelter) {
        if (shelter == null) {
            System.err.println("Shelter cannot be null");
            return -1;
        }

        if (shelter.getName() == null || shelter.getName().trim().isEmpty()) {
            System.err.println("Shelter name is required");
            return -1;
        }

        if (!isValidEmail(shelter.getEmail())) {
            System.err.println("Invalid email format");
            return -1;
        }

        if (shelterDAO.getByEmail(shelter.getEmail()) != null) {
            System.err.println("Shelter with this email already exists");
            return -1;
        }

        if (!isValidPhone(shelter.getPhone())) {
            System.err.println("Invalid phone number format");
            return -1;
        }

        if (shelter.getCapacity() <= 0) {
            System.err.println("Shelter capacity must be greater than 0");
            return -1;
        }

        if (shelter.getAddress() == null || shelter.getAddress().trim().isEmpty()) {
            System.err.println("Shelter address is required");
            return -1;
        }

        if (shelter.getCity() == null || shelter.getCity().trim().isEmpty()) {
            System.err.println("Shelter city is required");
            return -1;
        }

        return shelterDAO.insert(shelter);
    }

    public boolean updateShelter(Shelter shelter) {
        if (shelter == null || shelter.getShelterId() <= 0) {
            System.err.println("Invalid shelter");
            return false;
        }

        Shelter existingShelter = shelterDAO.getById(shelter.getShelterId());
        if (existingShelter == null) {
            System.err.println("Shelter not found");
            return false;
        }

        if (!isValidEmail(shelter.getEmail())) {
            System.err.println("Invalid email format");
            return false;
        }

        if (!isValidPhone(shelter.getPhone())) {
            System.err.println("Invalid phone number format");
            return false;
        }

        if (shelter.getCapacity() <= 0) {
            System.err.println("Shelter capacity must be greater than 0");
            return false;
        }

        return shelterDAO.update(shelter);
    }

    public boolean deleteShelter(int shelterId) {
        if (shelterId <= 0) {
            System.err.println("Invalid shelter ID");
            return false;
        }

        Shelter shelter = shelterDAO.getById(shelterId);
        if (shelter == null) {
            System.err.println("Shelter not found");
            return false;
        }

        return shelterDAO.delete(shelterId);
    }

    public Shelter getShelterById(int shelterId) {
        if (shelterId <= 0) {
            System.err.println("Invalid shelter ID");
            return null;
        }
        return shelterDAO.getById(shelterId);
    }

    public Shelter getShelterByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.err.println("Email is required");
            return null;
        }
        return shelterDAO.getByEmail(email);
    }

    public List<Shelter> getAllShelters() {
        return shelterDAO.getAll();
    }

    public List<Shelter> getSheltersByCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            System.err.println("City is required");
            return null;
        }
        return shelterDAO.getByCity(city);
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
