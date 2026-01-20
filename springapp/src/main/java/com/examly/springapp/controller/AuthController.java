package com.examly.springapp.controller;

import com.examly.springapp.model.AppUser;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:8081")
public class AuthController {

    @Autowired
    private UserService userService;

    public static class LoginRequest {
        public String email;
        public String password;
    }

    public static class AuthResponse {
        public String token;
        public String role;
        public String name;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {
        // Placeholder only: returns a fake token. Replace with real JWT when allowed to
        // edit pom.xml.
        AppUser u = userService.findByEmail(req.email).orElse(null);
        String role = u == null ? "EMPLOYEE" : u.getRole();
        String name = u == null ? "User" : u.getName();
        AuthResponse resp = new AuthResponse();
        resp.token = "FAKE.JWT.TOKEN";
        resp.role = role;
        resp.name = name;
        return resp;
    }

    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        // Expect passwordHash to already be hashed if you do client-side hashing;
        // otherwise store as-is (demo)
        if (user.getRole() == null)
            user.setRole("EMPLOYEE");
        return userService.register(user);
    }
}
