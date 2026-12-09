package com.user.controller;

import com.user.model.User;
import com.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
// config server test
import org.springframework.beans.factory.annotation.Value;

import java.util.List;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@RefreshScope // refresh config from config server automatically
@RestController
@RequestMapping("/users")
public class UserController {

    //config server test
    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    @Value("${app.message}")
    private String appMessage;
    //config server test end

    @Autowired
    private UserService service;

    @PostMapping
    public User addUser(@RequestBody User user) {
        return service.save(user);
    }

    @GetMapping
    public List<User> getUsers() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/admin")
    public String admin() {
        return "Admin API";
    }

    @GetMapping("/user")
    public String user() {
        return "User API";
    }

    @GetMapping("/profile")
    public String profile() {
        return "Logged In";
    }

    // config server test
    @GetMapping("/config")
    public String getConfig() {
        return "App Name: " + appName
                + ", Version: " + appVersion
                + ", Message: " + appMessage;
    }
}