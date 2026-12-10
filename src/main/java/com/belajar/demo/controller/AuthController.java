package com.belajar.demo.controller;

import com.belajar.demo.entity.User;
import com.belajar.demo.repository.UserRepository;
import com.belajar.demo.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j

public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest request, HttpServletRequest httpRequest) {
        if (userRepository.existsByUsername(request.getUsername())) {
            log.warn("[REGISTER FAILED] username={} already exists | ip={}", request.getUsername(),
                    httpRequest.getRemoteAddr());

            return ResponseEntity.badRequest().body(Map.of("error", "Username sudah terdaftar"));
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);

        log.info("[REGISTER SUCCESS] userId={} | username={} | ip={}",
                user.getId(), user.getUsername(), httpRequest.getRemoteAddr());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Registrasi berhasil", "username", user.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request, HttpServletRequest httpRequest) {
        try {
            var authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()));

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtService.generateToken(userDetails);
            log.info("[LOGIN SUCCESS] username={} | ip={}", request.getUsername(), httpRequest.getRemoteAddr());

            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "tokenType", "Bearer",
                    "username", userDetails.getUsername()));
        } catch (AuthenticationException ex) {
            log.warn("[LOGIN FAILED] username={} | ip={} | reason={}",
                    request.getUsername(), httpRequest.getRemoteAddr(), ex.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Username atau password salah"));
        }

    }

    @Data
    public static class AuthRequest {
        private String username;
        private String password;
    }

}
