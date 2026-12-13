package com.example.igor.fish_log.authorization.usecases.auth;

import com.example.igor.fish_log.authorization.domain.dto.auth.register.request.RegisterUserRequestDTO;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.authorization.repositories.UserRepository;
import com.example.igor.fish_log.shared.exception.custom.ConflictException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class RegisterUserUseCaseTest {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private RegisterUserUseCase registerUserUseCase;
    private RegisterUserRequestDTO dto;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        registerUserUseCase = new RegisterUserUseCase(userRepository, passwordEncoder);

        dto = new RegisterUserRequestDTO("test@gmail.com", "Test1234@");
    }

    @Test
    @DisplayName("Should Register User Successfully")
    void shouldRegisterUserSuccessfully(){
        //arrange
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(passwordEncoder.encode(dto.password())).thenReturn("ENCRYPTED-PASSWORD");

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User userToSave = invocation.getArgument(0);
            return User.builder()
                    .id(1L)
                    .email(userToSave.getEmail())
                    .passwordHash(userToSave.getPasswordHash())
                    .role(userToSave.getRole())
                    .emailVerified(userToSave.isEmailVerified())
                    .build();
        });

        //act
        Long result = registerUserUseCase.execute(dto);

        //assert
        assertNotNull(result);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());

        User userSaved = userCaptor.getValue();

        assertEquals(1L, result);
        assertEquals(dto.email(), userSaved.getEmail());
        assertEquals("ENCRYPTED-PASSWORD", userSaved.getPasswordHash());
    }

    @Test
    @DisplayName("Should Throw ConflictException When Email Already Exists")
    void shouldThrowConflictExceptionWhenEmailAlreadyExists(){
        //arrange
        when(userRepository.existsByEmail(anyString())).thenReturn(true);

        //act
        ConflictException exception = assertThrows(ConflictException.class,
                () -> registerUserUseCase.execute(dto));

        //assert
        assertEquals("Email Already Exists", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }

}