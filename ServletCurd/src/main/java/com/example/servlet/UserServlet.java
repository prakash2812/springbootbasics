package com.example.servlet;

import com.example.model.User;
import com.example.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "UserServlet", value = "/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    private String userToJson(User user) {
        return "{"
                + "\"id\": " + user.getId() + ", "
                + "\"name\": \"" + user.getName() + "\", "
                + "\"email\": \"" + user.getEmail() + "\", "
                + "\"mobile\": \"" + user.getMobile() + "\""
                + "}";
    }

    private String usersToJson(java.util.List<User> users) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < users.size(); i++) {
            json.append(userToJson(users.get(i)));
            if (i < users.size() - 1) {
                json.append(", ");
            }
        }
        json.append("]");
        return json.toString();
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id <= 0 || name == null || email == null || mobile == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("{\"error\": \"Invalid input parameters\"}");
            return;
        }
        // Create a new User object
        User user = new User(id, name, email, mobile);
        User addedUser = userService.addUser(user);
        response.setStatus(HttpServletResponse.SC_CREATED);
        response.getWriter().write("{\"message\": \"User added successfully\"}");
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle GET request
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            User user = userService.getUserById(id);
            if (user != null) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write(userToJson(user));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"error\": \"User not found\"}");
            }
        } else {
            // If no ID is provided, return all users
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("{\"users\": " + usersToJson(userService.getAllUsers()) + "}");
        }
    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id <= 0 || name == null || email == null || mobile == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");

            response.getWriter().write("{\"error\": \"Invalid input parameters\"}");
            return;
        }
        // Create a new User object
        User user = new User(id, name, email, mobile);
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("{\"error\": \"User not found\"}");
            return;
        }
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write("{\"message\": \"User updated successfully\"}");
    }

    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        if (id <= 0 || request.getParameter("id") == null) {
            userService.deleteAllUsers();
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");

            response.getWriter().write("{\"message\": \"All users deleted successfully\"}");
            return;
        }
        boolean isDeleted = userService.deleteUserById(id);
        if (isDeleted) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("{\"message\": \"User deleted successfully\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("{\"error\": \"User not found\"}");
        }
    }

}
