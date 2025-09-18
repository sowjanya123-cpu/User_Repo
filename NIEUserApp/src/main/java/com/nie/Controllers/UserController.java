package com.nie.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;

import com.nie.Models.User;
import com.nie.Services.UserService;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    // API to get all users (returns JSON)
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // API to create a new user (JSON)
    @PostMapping("/users")  
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // Serve HTML page at root
    @GetMapping("/")
    @ResponseBody
    public String home() {
        List<User> users = userService.getAllUsers();
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html><html><head><title>NIE User App</title></head><body>");
        sb.append("<h1>Welcome to NIE User App</h1>");
        sb.append("<h2>Users List:</h2>");
        sb.append("<ul>");
        for (User user : users) {
            sb.append("<li>").append(user.getUserName())
              .append(" - ").append(user.getEmail())
              .append(" - ").append(user.getMobile())
              .append("</li>");
        }
        sb.append("</ul>");

        sb.append("<h2>Add User:</h2>");
        sb.append("<form method='post' action='/addUser'>")
          .append("Name: <input type='text' name='userName'><br>")
          .append("Email: <input type='email' name='email'><br>")
          .append("Mobile: <input type='text' name='mobile'><br>")
          .append("Password: <input type='password' name='password'><br>")
          .append("<input type='submit' value='Add User'>")
          .append("</form>");

        sb.append("</body></html>");
        return sb.toString();
    }

    // Handle form submission from browser
    @PostMapping("/addUser")
    public String addUserFromForm(String userName, String email, String mobile, String password) {
        User user = new User();
        user.setUserName(userName);
        user.setEmail(email);
        user.setMobile(mobile);
        user.setPassword(password);
        userService.createUser(user);
        return "<script>window.location.href='/'</script>";
    }
}
