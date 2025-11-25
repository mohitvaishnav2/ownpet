package com.petadoption.service;

import com.petadoption.dao.PetDAO;
import com.petadoption.dao.ShelterDAO;
import com.petadoption.model.Pet;
import com.petadoption.model.Shelter;

import java.util.List;

public class PetService {
    private PetDAO petDAO;
    private ShelterDAO shelterDAO;

    public PetService() {
        this.petDAO = new PetDAO();
        this.shelterDAO = new ShelterDAO();
    }

    public int addPet(Pet pet) {
        if (pet == null) {
            System.err.println("Pet cannot be null");
            return -1;
        }

        if (pet.getName() == null || pet.getName().trim().isEmpty()) {
            System.err.println("Pet name is required");
            return -1;
        }

        if (pet.getAge() < 0) {
            System.err.println("Pet age cannot be negative");
            return -1;
        }

        Shelter shelter = shelterDAO.getById(pet.getShelterId());
        if (shelter == null) {
            System.err.println("Shelter not found");
            return -1;
        }

        List<Pet> shelterPets = petDAO.getByShelter(pet.getShelterId());
        if (shelterPets.size() >= shelter.getCapacity()) {
            System.err.println("Shelter has reached maximum capacity");
            return -1;
        }

        if (!isValidGender(pet.getGender())) {
            System.err.println("Invalid gender. Must be Male, Female, or Unknown");
            return -1;
        }

        if (!isValidAdoptionStatus(pet.getAdoptionStatus())) {
            System.err.println("Invalid adoption status. Must be Available, Pending, or Adopted");
            return -1;
        }

        return petDAO.insert(pet);
    }

    public boolean updatePet(Pet pet) {
        if (pet == null || pet.getPetId() <= 0) {
            System.err.println("Invalid pet");
            return false;
        }

        Pet existingPet = petDAO.getById(pet.getPetId());
        if (existingPet == null) {
            System.err.println("Pet not found");
            return false;
        }

        if (pet.getAge() < 0) {
            System.err.println("Pet age cannot be negative");
            return false;
        }

        if (!isValidGender(pet.getGender())) {
            System.err.println("Invalid gender");
            return false;
        }

        if (!isValidAdoptionStatus(pet.getAdoptionStatus())) {
            System.err.println("Invalid adoption status");
            return false;
        }

        return petDAO.update(pet);
    }

    public boolean deletePet(int petId) {
        if (petId <= 0) {
            System.err.println("Invalid pet ID");
            return false;
        }

        Pet pet = petDAO.getById(petId);
        if (pet == null) {
            System.err.println("Pet not found");
            return false;
        }

        return petDAO.delete(petId);
    }

    public Pet getPetById(int petId) {
        if (petId <= 0) {
            System.err.println("Invalid pet ID");
            return null;
        }
        return petDAO.getById(petId);
    }

    public List<Pet> getAllPets() {
        return petDAO.getAll();
    }

    public List<Pet> getAvailablePets() {
        return petDAO.getByStatus("Available");
    }

    public List<Pet> getPetsByStatus(String status) {
        if (!isValidAdoptionStatus(status)) {
            System.err.println("Invalid adoption status");
            return null;
        }
        return petDAO.getByStatus(status);
    }

    public List<Pet> getPetsByShelter(int shelterId) {
        if (shelterId <= 0) {
            System.err.println("Invalid shelter ID");
            return null;
        }
        return petDAO.getByShelter(shelterId);
    }

    public boolean updateAdoptionStatus(int petId, String status) {
        if (petId <= 0) {
            System.err.println("Invalid pet ID");
            return false;
        }

        if (!isValidAdoptionStatus(status)) {
            System.err.println("Invalid adoption status");
            return false;
        }

        Pet pet = petDAO.getById(petId);
        if (pet == null) {
            System.err.println("Pet not found");
            return false;
        }

        return petDAO.updateAdoptionStatus(petId, status);
    }

    private boolean isValidGender(String gender) {
        return gender != null && 
               (gender.equalsIgnoreCase("Male") || 
                gender.equalsIgnoreCase("Female") || 
                gender.equalsIgnoreCase("Unknown"));
    }

    private boolean isValidAdoptionStatus(String status) {
        return status != null && 
               (status.equalsIgnoreCase("Available") || 
                status.equalsIgnoreCase("Pending") || 
                status.equalsIgnoreCase("Adopted"));
    }
}
