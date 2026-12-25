package org.kartik.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.kartik.model.User;
import org.kartik.service.userService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class userServlet extends HttpServlet {

    private userService userService = new userService();

    @Override
    public void doPost(HttpServletRequest httpServletRequest,
                       HttpServletResponse httpServletResponse) throws IOException {

        String idParam = httpServletRequest.getParameter("id");
        String name = httpServletRequest.getParameter("name");
        String email = httpServletRequest.getParameter("email");
        String mobile = httpServletRequest.getParameter("mobile");

        httpServletResponse.setContentType("application/json");

        if (idParam == null || idParam.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || mobile == null || mobile.trim().isEmpty()) {

            httpServletResponse.setStatus(400);
            httpServletResponse.getWriter().write(
                    "{\"message\":\"Fields are missing\"}"
            );
            return;
        }

        Integer id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            httpServletResponse.setStatus(400);
            httpServletResponse.getWriter().write(
                    "{\"message\":\"Invalid ID\"}"
            );
            return;
        }

        User user = new User(name, id, email, mobile);

        User createdUser = userService.createUser(user);

        httpServletResponse.setStatus(201);
        httpServletResponse.getWriter().write(
                "{\"message\":\"User added successfully\"}"
        );
    }


    @Override
    public void doGet (HttpServletRequest httpServletRequest,
                       HttpServletResponse httpServletResponse) throws IOException {
        String idParam = httpServletRequest.getParameter("id");
        if (idParam == null){
            List<User> users = userService.getAllUsers();
            httpServletResponse.setStatus(200);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write(usersToJson(users));
            return;
        }
        Integer id = Integer.parseInt(idParam);
        User userRes = userService.getUserById(id);

        if (userRes == null) {
            httpServletResponse.setStatus(404);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write("{\"message\" : \"Fields are missing\"}");
            return;
        }
        httpServletResponse.setStatus(200);
        httpServletResponse.setContentType("application/json");
        httpServletResponse.getWriter().write(userToJson(userRes));

    }

    @Override
    public void doPut(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        response.setContentType("application/json");

        // Validate ID
        if (idParam == null || idParam.trim().isEmpty()) {
            response.setStatus(400);
            response.getWriter().write(
                    "{\"message\":\"ID is required\"}"
            );
            return;
        }

        // Convert ID
        int id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.setStatus(400);
            response.getWriter().write(
                    "{\"message\":\"Invalid ID\"}"
            );
            return;
        }

        // Validate remaining fields
        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || mobile == null || mobile.trim().isEmpty()) {

            response.setStatus(400);
            response.getWriter().write(
                    "{\"message\":\"Fields are missing\"}"
            );
            return;
        }

        // Create updated user object
        User updatedUser = new User(name, id, email, mobile);

        // Call service method
        User userRes = userService.updateUser(id, updatedUser);

        // Check whether user exists
        if (userRes == null) {
            response.setStatus(404);
            response.getWriter().write(
                    "{\"message\":\"User not found\"}"
            );
            return;
        }

        response.setStatus(200);
        response.getWriter().write(userToJson(userRes));
    }

    @Override
    public void doDelete (HttpServletRequest httpServletRequest,
                          HttpServletResponse httpServletResponse) throws IOException {
        String idparam = httpServletRequest.getParameter("id");
        if (idparam == null) {
            userService.deleteAll();
            httpServletResponse.setStatus(200);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write("{\n" +
                    "    \"user\" : \"deleted\"\n" +
                    "}");
            return;
        }
        Integer id;
        try {
            id = Integer.parseInt(idparam);
        } catch (NumberFormatException e) {
            httpServletResponse.setStatus(400);
            httpServletResponse.getWriter().write(
                    "{\"message\":\"Invalid ID\"}"
            );
            return;
        }
        userService.deleteUserByid(id);
        httpServletResponse.setStatus(200);
        httpServletResponse.setContentType("application/json");
        httpServletResponse.getWriter().write("{\"message\":\"User deleted successfully\"}");
        return;
    }
    private String userToJson(User user){
        return "{\n" +
                "\"id\": " + user.getId() + ",\n" +
                "\"name\": \"" + user.getName() + "\",\n" +
                "\"email\": \"" + user.getEmail() + "\",\n" +
                "\"mobile\": \"" + user.getMobile() + "\"\n" +
                "}";
    }
    private String usersToJson(List<User> users){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < users.size(); i++){
            sb.append(userToJson(users.get(i)));
            if (i < users.size()-1){
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
