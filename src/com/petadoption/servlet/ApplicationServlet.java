package com.petadoption.servlet;

import com.petadoption.model.Application;
import com.petadoption.service.ApplicationService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * ApplicationServlet - Handles adoption application operations
 */
public class ApplicationServlet extends HttpServlet {
    private ApplicationService applicationService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        applicationService = new ApplicationService();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession(false);
        
        try {
            if ("myApplications".equals(action)) {
                if (session != null) {
                    Integer userId = (Integer) session.getAttribute("userId");
                    if (userId != null) {
                        List<Application> applications = applicationService.getApplicationsByUserId(userId);
                        request.setAttribute("applications", applications);
                        request.getRequestDispatcher("/WEB-INF/views/my-applications.jsp").forward(request, response);
                        return;
                    }
                }
                response.sendRedirect(request.getContextPath() + "/login");
            } else if ("json".equals(action)) {
                List<Application> applications = applicationService.getAllApplications();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.print(gson.toJson(applications));
                out.flush();
            } else {
                List<Application> applications = applicationService.getAllApplications();
                request.setAttribute("applications", applications);
                request.getRequestDispatcher("/WEB-INF/views/application-list.jsp").forward(request, response);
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
        HttpSession session = request.getSession(false);

        try {
            if ("submit".equals(action)) {
                Integer userId = (Integer) session.getAttribute("userId");
                int petId = Integer.parseInt(request.getParameter("petId"));
                String message = request.getParameter("message");

                if (userId != null) {
                    Application application = new Application(userId, petId, message, "Pending");
                    int appId = applicationService.addApplication(application);
                    
                    if (appId > 0) {
                        response.sendRedirect(request.getContextPath() + "/applications?action=myApplications&success=submitted");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/pets?error=applicationfailed");
                    }
                } else {
                    response.sendRedirect(request.getContextPath() + "/login");
                }
            } else if ("updateStatus".equals(action)) {
                int applicationId = Integer.parseInt(request.getParameter("applicationId"));
                String status = request.getParameter("status");
                
                Application application = applicationService.getApplicationById(applicationId);
                if (application != null) {
                    application.setStatus(status);
                    boolean updated = applicationService.updateApplication(application);
                    
                    if (updated) {
                        response.sendRedirect(request.getContextPath() + "/applications?success=statusupdated");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/applications?error=updatefailed");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/applications?error=" + e.getMessage());
        }
    }
}
