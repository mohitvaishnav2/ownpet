package com.petadoption.servlet;

import com.petadoption.model.Pet;
import com.petadoption.service.PetService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * HomeServlet - Main landing page servlet
 * Displays available pets for adoption
 */
public class HomeServlet extends HttpServlet {
    private PetService petService;

    @Override
    public void init() throws ServletException {
        petService = new PetService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Get all available pets
            List<Pet> availablePets = petService.getAllPets();
            
            // Filter only available pets
            availablePets.removeIf(pet -> !"Available".equals(pet.getAdoptionStatus()));
            
            // Set attributes for JSP
            request.setAttribute("pets", availablePets);
            request.setAttribute("totalPets", availablePets.size());
            
            // Forward to home page
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Failed to load pets: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
