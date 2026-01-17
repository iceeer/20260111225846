package com.property.service.impl;

import com.property.config.JwtConfig;
import com.property.dto.AuthResponse;
import com.property.dto.LoginRequest;
import com.property.dto.RegisterRequest;
import com.property.exception.ResourceAlreadyExistsException;
import com.property.exception.ResourceNotFoundException;
import com.property.model.User;
import com.property.repository.UserRepository;
import com.property.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtConfig jwtConfig;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResourceAlreadyExistsException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        if (request.getPhone() != null && userRepository.existsByPhone(request.getPhone())) {
            throw new ResourceAlreadyExistsException("Phone already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .realName(request.getRealName())
                .status(User.UserStatus.ACTIVE)
                .role(User.UserRole.RESIDENT)
                .enabled(true)
                .build();

        Set<String> authorities = new HashSet<>();
        authorities.add("ROLE_RESIDENT");
        authorities.add("READ");
        user.setAuthorities(authorities);

        user = userRepository.save(user);

        String token = jwtConfig.generateToken(user.getUsername());
        String refreshToken = jwtConfig.generateRefreshToken(user.getUsername());

        log.info("User registered successfully: {}", user.getUsername());

        return AuthResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(user)
                .build();
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtConfig.generateToken(username);
        String refreshToken = jwtConfig.generateRefreshToken(username);

        log.info("User logged in successfully: {}", username);

        return AuthResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(user)
                .build();
    }

    @Override
    public AuthResponse refreshToken(String refreshToken) {
        String username = jwtConfig.extractUsername(refreshToken);

        if (username != null && jwtConfig.validateToken(refreshToken, username)) {
            String newToken = jwtConfig.generateToken(username);
            String newRefreshToken = jwtConfig.generateRefreshToken(username);

            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));

            return AuthResponse.builder()
                    .token(newToken)
                    .refreshToken(newRefreshToken)
                    .user(user)
                    .build();
        }

        throw new ResourceNotFoundException("Invalid or expired refresh token");
    }
}
