package com.nmquan.integrateauth.controller;

import com.nmquan.integrateauth.config.JwtUtils;
import com.nmquan.integrateauth.dto.LoginRequest;
import com.nmquan.integrateauth.dto.RegisterRequest;
import com.nmquan.integrateauth.entity.User;
import com.nmquan.integrateauth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequestMapping("/auth")
@RestController
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtUtils.generateToken(request.getEmail());
        return ResponseEntity.ok(token);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        User existingUser = userRepository.findByEmail(request.getEmail()).orElse(null);
        if(existingUser != null) {
            if(existingUser.getProvider() == null || existingUser.getProvider().isEmpty()) {
                existingUser.setProvider("LOCAL");
            }
            else {
                List<String> providers = new ArrayList<>(Arrays.asList(existingUser.getProvider().split(",")));
                if (providers.contains("LOCAL")) {
                    throw new RuntimeException("LOCAL");
                }
                providers.add("LOCAL");
                existingUser.setName(request.getName());
                existingUser.setPassword(passwordEncoder.encode(request.getPassword()));
                existingUser.setProvider(String.join(",", providers));
            }
            existingUser = userRepository.save(existingUser);
        } else {
            User newUser = User.builder()
                    .email(request.getEmail())
                    .name(request.getName())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .provider("LOCAL")
                    .build();
            existingUser = userRepository.save(newUser);
        }
        return ResponseEntity.ok(existingUser.getId());
    }

}
