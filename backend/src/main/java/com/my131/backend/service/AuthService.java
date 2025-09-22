package com.my131.backend.service;

import com.my131.backend.dto.AuthRequest;
import com.my131.backend.dto.AuthResponse;
import com.my131.backend.dto.RegisterRequest;
import com.my131.backend.dto.UserDto;
import com.my131.backend.entity.AuthProvider;
import com.my131.backend.entity.User;
import com.my131.backend.exception.UserAlreadyExistsException;
import com.my131.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public AuthResponse register(RegisterRequest request) {
        // 중복체크 username, email

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException("Username already exist");
        }

        if (userRepository.existByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already exist");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .provider(AuthProvider.LOCAL)
                .build();

        user = userRepository.save(user);

        String jwtToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return AuthResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .user(UserDto.fromEntity(user))
                .build();
    }

}
