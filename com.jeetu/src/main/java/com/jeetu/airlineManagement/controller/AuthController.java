package com.jeetu.airlineManagement.controller;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.jeetu.airlineManagement.entity.User;
import com.jeetu.airlineManagement.repository.UserRepository;
import com.jeetu.airlineManagement.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User user) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
//        );
//
//        String token = jwtUtil.generateToken(authentication.getName());
//        return ResponseEntity.ok(token);
//    }
//}
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User user) {
//        Authentication authentication = authenticationManager.authenticate(
//            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
//        );
//
//        String token = jwtUtil.generateToken(authentication.getName());
//
//        // Fetch full user details from DB
//        User fullUser = userRepository.findByUsername(user.getUsername()).orElseThrow();
//
//        return ResponseEntity.ok(Map.of(
//            "token", token,
//            "user", Map.of(
//                "username", fullUser.getUsername(),
//                "role", fullUser.getRole()
//            )
//        ));
//    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
        );

        User fullUser = userRepository.findByUsername(user.getUsername()).orElseThrow();

        String token = jwtUtil.generateToken(fullUser); // Pass User object

        return ResponseEntity.ok(Map.of(
            "token", token,
            "user", Map.of(
                "username", fullUser.getUsername(),
                "role", fullUser.getRole()
            )
        ));
    }
}
