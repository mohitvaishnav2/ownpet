package com.petadoption.servlet;

import com.petadoption.model.User;
import com.petadoption.service.UserService;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * UserServlet - Manages user operations
 */
public class UserServlet extends HttpServlet {
    private UserService userService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        userService = new UserService();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String userIdParam = request.getParameter("id");

        try {
            if ("view".equals(action) && userIdParam != null) {
                int userId = Integer.parseInt(userIdParam);
                User user = userService.getUserById(userId);
                
                if (user != null) {
                    request.setAttribute("user", user);
                    request.getRequestDispatcher("/WEB-INF/views/user-profile.jsp").forward(request, response);
                } else {
                    response.sendRedirect(request.getContextPath() + "/users?error=notfound");
                }
            } else if ("json".equals(action)) {
                List<User> users = userService.getAllUsers();
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.print(gson.toJson(users));
                out.flush();
            } else {
                List<User> users = userService.getAllUsers();
                request.setAttribute("users", users);
                request.getRequestDispatcher("/WEB-INF/views/user-list.jsp").forward(request, response);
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
            if ("update".equals(action)) {
                int userId = Integer.parseInt(request.getParameter("userId"));
                User user = extractUserFromRequest(request);
                user.setUserId(userId);
                
                boolean updated = userService.updateUser(user);
                if (updated) {
                    response.sendRedirect(request.getContextPath() + "/users?action=view&id=" + userId + "&success=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/users?error=updatefailed");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/users?error=" + e.getMessage());
        }
    }

    private User extractUserFromRequest(HttpServletRequest request) {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String zipCode = request.getParameter("zipCode");

        return new User(firstName, lastName, email, phone, address, city, state, zipCode);
    }
}
