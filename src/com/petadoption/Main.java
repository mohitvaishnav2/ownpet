package com.petadoption;

import com.petadoption.model.Application;
import com.petadoption.model.Pet;
import com.petadoption.model.Shelter;
import com.petadoption.model.User;
import com.petadoption.service.ApplicationService;
import com.petadoption.service.PetService;
import com.petadoption.service.ShelterService;
import com.petadoption.service.UserService;
import com.petadoption.util.DBConnection;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Pet Adoption System Demo ===\n");

        DBConnection.testConnection();
        System.out.println();

        ShelterService shelterService = new ShelterService();
        UserService userService = new UserService();
        PetService petService = new PetService();
        ApplicationService applicationService = new ApplicationService();

        System.out.println("--- Adding Shelter ---");
        Shelter shelter = new Shelter(
            "Paws & Claws Shelter",
            "789 Animal Ave",
            "Los Angeles",
            "California",
            "90001",
            "555-0201",
            "info@pawsandclaws.com",
            100
        );
        int shelterId = shelterService.addShelter(shelter);
        if (shelterId > 0) {
            System.out.println("Shelter added successfully with ID: " + shelterId);
        } else {
            System.out.println("Failed to add shelter");
        }
        System.out.println();

        System.out.println("--- Adding User ---");
        User user = new User(
            "Alice",
            "Johnson",
            "alice.johnson@email.com",
            "555-1234",
            "123 Oak Street",
            "Los Angeles",
            "California",
            "90002"
        );
        int userId = userService.registerUser(user);
        if (userId > 0) {
            System.out.println("User registered successfully with ID: " + userId);
        } else {
            System.out.println("Failed to register user");
        }
        System.out.println();

        System.out.println("--- Adding Pet ---");
        Pet pet = new Pet(
            "Buddy",
            "Dog",
            "Golden Retriever",
            3,
            "Male",
            "Large",
            "Golden",
            "Friendly and energetic dog",
            "Available",
            shelterId
        );
        int petId = petService.addPet(pet);
        if (petId > 0) {
            System.out.println("Pet added successfully with ID: " + petId);
        } else {
            System.out.println("Failed to add pet");
        }
        System.out.println();

        System.out.println("--- Submitting Adoption Application ---");
        Application application = new Application(
            userId,
            petId,
            "Pending",
            "I would love to adopt this pet"
        );
        int applicationId = applicationService.submitApplication(application);
        if (applicationId > 0) {
            System.out.println("Application submitted successfully with ID: " + applicationId);
        } else {
            System.out.println("Failed to submit application");
        }
        System.out.println();

        System.out.println("--- Viewing All Pets ---");
        List<Pet> allPets = petService.getAllPets();
        for (Pet p : allPets) {
            System.out.println(p);
        }
        System.out.println();

        System.out.println("--- Viewing Application Details ---");
        Application retrievedApplication = applicationService.getApplicationById(applicationId);
        if (retrievedApplication != null) {
            System.out.println(retrievedApplication);
        }
        System.out.println();

        System.out.println("--- Approving Application ---");
        boolean approved = applicationService.approveApplication(applicationId);
        if (approved) {
            System.out.println("Application approved successfully");
        } else {
            System.out.println("Failed to approve application");
        }
        System.out.println();

        System.out.println("--- Updated Application Status ---");
        Application updatedApplication = applicationService.getApplicationById(applicationId);
        if (updatedApplication != null) {
            System.out.println(updatedApplication);
        }
        System.out.println();

        System.out.println("--- Updated Pet Status ---");
        Pet updatedPet = petService.getPetById(petId);
        if (updatedPet != null) {
            System.out.println(updatedPet);
        }
        System.out.println();

        System.out.println("--- Viewing Available Pets ---");
        List<Pet> availablePets = petService.getAvailablePets();
        System.out.println("Number of available pets: " + availablePets.size());
        for (Pet p : availablePets) {
            System.out.println(p.getName() + " - " + p.getSpecies());
        }
        System.out.println();

        System.out.println("--- Viewing All Users ---");
        List<User> allUsers = userService.getAllUsers();
        for (User u : allUsers) {
            System.out.println(u.getFirstName() + " " + u.getLastName() + " - " + u.getEmail());
        }
        System.out.println();

        System.out.println("--- Viewing All Shelters ---");
        List<Shelter> allShelters = shelterService.getAllShelters();
        for (Shelter s : allShelters) {
            System.out.println(s.getName() + " - " + s.getCity() + " - Capacity: " + s.getCapacity());
        }
        System.out.println();

        System.out.println("--- Viewing Pending Applications ---");
        List<Application> pendingApplications = applicationService.getPendingApplications();
        System.out.println("Number of pending applications: " + pendingApplications.size());
        System.out.println();

        System.out.println("Demo completed successfully!");
    }
}
