package com.petadoption.service;

import com.petadoption.dao.ApplicationDAO;
import com.petadoption.dao.PetDAO;
import com.petadoption.dao.UserDAO;
import com.petadoption.model.Application;
import com.petadoption.model.Pet;
import com.petadoption.model.User;

import java.util.List;

public class ApplicationService {
    private ApplicationDAO applicationDAO;
    private UserDAO userDAO;
    private PetDAO petDAO;

    public ApplicationService() {
        this.applicationDAO = new ApplicationDAO();
        this.userDAO = new UserDAO();
        this.petDAO = new PetDAO();
    }

    public int submitApplication(Application application) {
        if (application == null) {
            System.err.println("Application cannot be null");
            return -1;
        }

        User user = userDAO.getById(application.getUserId());
        if (user == null) {
            System.err.println("User not found");
            return -1;
        }

        Pet pet = petDAO.getById(application.getPetId());
        if (pet == null) {
            System.err.println("Pet not found");
            return -1;
        }

        if (!pet.getAdoptionStatus().equalsIgnoreCase("Available")) {
            System.err.println("Pet is not available for adoption");
            return -1;
        }

        List<Application> existingApplications = applicationDAO.getByUser(application.getUserId());
        for (Application app : existingApplications) {
            if (app.getPetId() == application.getPetId() && app.getStatus().equalsIgnoreCase("Pending")) {
                System.err.println("User has already submitted an application for this pet");
                return -1;
            }
        }

        if (application.getMessage() == null || application.getMessage().trim().isEmpty()) {
            System.err.println("Application message is required");
            return -1;
        }

        return applicationDAO.insert(application);
    }

    public boolean updateApplication(Application application) {
        if (application == null || application.getApplicationId() <= 0) {
            System.err.println("Invalid application");
            return false;
        }

        Application existingApplication = applicationDAO.getById(application.getApplicationId());
        if (existingApplication == null) {
            System.err.println("Application not found");
            return false;
        }

        if (!isValidStatus(application.getStatus())) {
            System.err.println("Invalid application status");
            return false;
        }

        return applicationDAO.update(application);
    }

    public boolean deleteApplication(int applicationId) {
        if (applicationId <= 0) {
            System.err.println("Invalid application ID");
            return false;
        }

        Application application = applicationDAO.getById(applicationId);
        if (application == null) {
            System.err.println("Application not found");
            return false;
        }

        return applicationDAO.delete(applicationId);
    }

    public Application getApplicationById(int applicationId) {
        if (applicationId <= 0) {
            System.err.println("Invalid application ID");
            return null;
        }
        return applicationDAO.getById(applicationId);
    }

    public List<Application> getAllApplications() {
        return applicationDAO.getAll();
    }

    public List<Application> getApplicationsByUser(int userId) {
        if (userId <= 0) {
            System.err.println("Invalid user ID");
            return null;
        }
        return applicationDAO.getByUser(userId);
    }

    public List<Application> getApplicationsByPet(int petId) {
        if (petId <= 0) {
            System.err.println("Invalid pet ID");
            return null;
        }
        return applicationDAO.getByPet(petId);
    }

    public List<Application> getPendingApplications() {
        return applicationDAO.getByStatus("Pending");
    }

    public boolean approveApplication(int applicationId) {
        if (applicationId <= 0) {
            System.err.println("Invalid application ID");
            return false;
        }

        Application application = applicationDAO.getById(applicationId);
        if (application == null) {
            System.err.println("Application not found");
            return false;
        }

        if (!application.getStatus().equalsIgnoreCase("Pending")) {
            System.err.println("Only pending applications can be approved");
            return false;
        }

        Pet pet = petDAO.getById(application.getPetId());
        if (pet == null) {
            System.err.println("Pet not found");
            return false;
        }

        if (!pet.getAdoptionStatus().equalsIgnoreCase("Available")) {
            System.err.println("Pet is not available for adoption");
            return false;
        }

        boolean statusUpdated = applicationDAO.updateStatus(applicationId, "Approved");
        if (statusUpdated) {
            petDAO.updateAdoptionStatus(application.getPetId(), "Adopted");
            
            List<Application> otherApplications = applicationDAO.getByPet(application.getPetId());
            for (Application app : otherApplications) {
                if (app.getApplicationId() != applicationId && app.getStatus().equalsIgnoreCase("Pending")) {
                    applicationDAO.updateStatus(app.getApplicationId(), "Rejected");
                }
            }
            return true;
        }
        return false;
    }

    public boolean rejectApplication(int applicationId) {
        if (applicationId <= 0) {
            System.err.println("Invalid application ID");
            return false;
        }

        Application application = applicationDAO.getById(applicationId);
        if (application == null) {
            System.err.println("Application not found");
            return false;
        }

        if (!application.getStatus().equalsIgnoreCase("Pending")) {
            System.err.println("Only pending applications can be rejected");
            return false;
        }

        return applicationDAO.updateStatus(applicationId, "Rejected");
    }

    private boolean isValidStatus(String status) {
        return status != null && 
               (status.equalsIgnoreCase("Pending") || 
                status.equalsIgnoreCase("Approved") || 
                status.equalsIgnoreCase("Rejected"));
    }

    // Get all applications by a specific user
    public List<Application> getApplicationsByUserId(Integer userId) {
        if (userId == null || userId <= 0) {
            System.err.println("Invalid user ID");
            return List.of(); // Return empty list
        }
        return applicationDAO.getByUser(userId);
    }

    // Add a new application (alias for submitApplication for compatibility)
    public int addApplication(Application application) {
        return submitApplication(application);
    }
}
