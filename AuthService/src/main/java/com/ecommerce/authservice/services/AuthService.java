package com.ecommerce.authservice.services;

import com.ecommerce.authservice.dtos.*;
import com.ecommerce.authservice.entities.RefreshToken;
import com.ecommerce.authservice.entities.User;
import com.ecommerce.authservice.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService( UserRepository userRepository, RefreshTokenService refreshTokenService, JwtService jwtService, PasswordEncoder passwordEncoder ) {
        this.userRepository = userRepository;
        this.refreshTokenService = refreshTokenService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponseDto login(UserLoginRequestDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String accessToken = jwtService.generateAccessToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .build();
    }

    public AuthResponseDto refreshToken(RefreshTokenRequestDto request) {
        RefreshToken token = refreshTokenService.findByToken(request.getRefreshToken());
        refreshTokenService.verifyExpiration(token);

        User user = token.getUser();
        String accessToken = jwtService.generateAccessToken(user);

        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(token.getToken())
                .build();
    }
}
