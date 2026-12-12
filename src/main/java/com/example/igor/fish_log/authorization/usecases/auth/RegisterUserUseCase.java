package com.example.igor.fish_log.authorization.usecases.auth;

import com.example.igor.fish_log.authorization.domain.dto.auth.register.request.RegisterUserRequestDTO;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.authorization.domain.enums.UserRole;
import com.example.igor.fish_log.authorization.repositories.UserRepository;
import com.example.igor.fish_log.shared.exception.custom.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Long execute(RegisterUserRequestDTO dto){
        String normalizedEmail = dto.email().trim().toLowerCase();

        if(userRepository.existsByEmail(normalizedEmail)){
            throw new ConflictException("Email Already Exists");
        }

        String encryptedPassword = passwordEncoder.encode(dto.password());

        User user = User.builder()
                .email(normalizedEmail)
                .passwordHash(encryptedPassword)
                .active(true)
                .emailVerified(false)
                .role(UserRole.USER)
                .build();

        User userSaved = userRepository.save(user);
        return userSaved.getId();
    }

}
