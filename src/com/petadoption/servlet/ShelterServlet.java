package com.petadoption.servlet;

import com.petadoption.model.Shelter;
import com.petadoption.service.ShelterService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * ShelterServlet - Manages shelter operations
 */
public class ShelterServlet extends HttpServlet {
    private ShelterService shelterService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        shelterService = new ShelterService();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String shelterIdParam = request.getParameter("id");

        try {
            if ("view".equals(action) && shelterIdParam != null) {
                int shelterId = Integer.parseInt(shelterIdParam);
                Shelter shelter = shelterService.getShelterById(shelterId);
                
                if (shelter != null) {
                    request.setAttribute("shelter", shelter);
                    request.getRequestDispatcher("/WEB-INF/views/shelter-details.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/shelters?error=notfound");
                }
            } else if ("json".equals(action)) {
                List<Shelter> shelters = shelterService.getAllShelters();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.print(gson.toJson(shelters));
                out.flush();
            } else {
                List<Shelter> shelters = shelterService.getAllShelters();
                request.setAttribute("shelters", shelters);
                request.getRequestDispatcher("/WEB-INF/views/shelter-list.jsp").forward(request, response);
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
                Shelter shelter = extractShelterFromRequest(request);
                int shelterId = shelterService.addShelter(shelter);
                
                if (shelterId > 0) {
                    response.sendRedirect(request.getContextPath() + "/shelters?success=added");
                } else {
                    response.sendRedirect(request.getContextPath() + "/shelters?error=failed");
                }
            } else if ("update".equals(action)) {
                Shelter shelter = extractShelterFromRequest(request);
                shelter.setShelterId(Integer.parseInt(request.getParameter("shelterId")));
                
                boolean updated = shelterService.updateShelter(shelter);
                if (updated) {
                    response.sendRedirect(request.getContextPath() + "/shelters?success=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/shelters?error=updatefailed");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/shelters?error=" + e.getMessage());
        }
    }

    private Shelter extractShelterFromRequest(HttpServletRequest request) {
        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String zipCode = request.getParameter("zipCode");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        int capacity = Integer.parseInt(request.getParameter("capacity"));

        return new Shelter(name, address, city, state, zipCode, phone, email, capacity);
    }
}
