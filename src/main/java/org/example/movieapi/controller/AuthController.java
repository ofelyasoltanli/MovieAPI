package org.example.movieapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.movieapi.entity.User;
import org.example.movieapi.security.CustomUserDetails;
import org.example.movieapi.security.JwtUtil;
import org.example.movieapi.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        User savedUser = userService.register(user);
        return "User registered with ID: " + savedUser.getId();
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        CustomUserDetails principal = (CustomUserDetails) authentication.getPrincipal();
        String token = jwtUtil.generateToken(principal.getUsername());

        return "Bearer " + token;
    }
}
