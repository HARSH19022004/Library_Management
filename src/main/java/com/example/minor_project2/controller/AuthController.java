package com.example.minor_project2.controller;

import com.example.minor_project2.dtos.LoginRequestDTO;
import com.example.minor_project2.dtos.LoginResponseDTO;
import com.example.minor_project2.repositories.UserRepository;
import com.example.minor_project2.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // generate token
        String token = jwtUtil.generateToken(request.getUsername());

        // fetch user role (from DB or auth object)
        var user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        String role = user.getAuthorities().iterator().next().getAuthority();

        return ResponseEntity.ok(new LoginResponseDTO(token, request.getUsername()));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok("Logged out. Please delete the token on client side.");
    }
}
