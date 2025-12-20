package com.petadoption.servlet;

import com.petadoption.model.Pet;
import com.petadoption.service.PetService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * PetServlet - Handles all pet-related operations
 * Supports REST-like operations: GET, POST, PUT, DELETE
 */
public class PetServlet extends HttpServlet {
    private PetService petService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        petService = new PetService();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String petIdParam = request.getParameter("id");

        try {
            if ("view".equals(action) && petIdParam != null) {
                // View single pet
                int petId = Integer.parseInt(petIdParam);
                Pet pet = petService.getPetById(petId);
                
                if (pet != null) {
                    request.setAttribute("pet", pet);
                    request.getRequestDispatcher("/WEB-INF/views/pet-details.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/pets?error=notfound");
                }
            } else if ("json".equals(action)) {
                // Return JSON for AJAX
                List<Pet> pets = petService.getAllPets();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.print(gson.toJson(pets));
                out.flush();
            } else if ("edit".equals(action) && petIdParam != null) {
                // Edit form
                int petId = Integer.parseInt(petIdParam);
                Pet pet = petService.getPetById(petId);
                request.setAttribute("pet", pet);
                request.getRequestDispatcher("/WEB-INF/views/pet-form.jsp").forward(request, response);
            } else {
                // List all pets
                List<Pet> pets = petService.getAllPets();
                request.setAttribute("pets", pets);
                request.getRequestDispatcher("/WEB-INF/views/pet-list.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {
                // Add new pet
                Pet pet = extractPetFromRequest(request);
                int petId = petService.addPet(pet);
                
                if (petId > 0) {
                    response.sendRedirect(request.getContextPath() + "/pets?success=added");
                } else {
                    response.sendRedirect(request.getContextPath() + "/pets?error=failed");
                }
            } else if ("update".equals(action)) {
                // Update existing pet
                Pet pet = extractPetFromRequest(request);
                pet.setPetId(Integer.parseInt(request.getParameter("petId")));
                
                boolean updated = petService.updatePet(pet);
                if (updated) {
                    response.sendRedirect(request.getContextPath() + "/pets?success=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/pets?error=updatefailed");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/pets?error=" + e.getMessage());
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String petIdParam = request.getParameter("id");
        
        try {
            int petId = Integer.parseInt(petIdParam);
            boolean deleted = petService.deletePet(petId);
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.print("{\"success\":" + deleted + "}");
            out.flush();
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            PrintWriter out = response.getWriter();
            out.print("{\"success\":false,\"error\":\"" + e.getMessage() + "\"}");
            out.flush();
        }
    }

    private Pet extractPetFromRequest(HttpServletRequest request) {
        String name = request.getParameter("name");
        String species = request.getParameter("species");
        String breed = request.getParameter("breed");
        int age = Integer.parseInt(request.getParameter("age"));
        String gender = request.getParameter("gender");
        String size = request.getParameter("size");
        String color = request.getParameter("color");
        String description = request.getParameter("description");
        String adoptionStatus = request.getParameter("adoptionStatus");
        int shelterId = Integer.parseInt(request.getParameter("shelterId"));

        return new Pet(name, species, breed, age, gender, size, color, 
                      description, adoptionStatus, shelterId);
    }
}
