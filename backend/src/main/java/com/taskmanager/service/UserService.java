package com.taskmanager.service;

import com.taskmanager.dto.request.UserRequestDto;
import com.taskmanager.dto.response.UserResponseDto;
import com.taskmanager.entity.User;
import com.taskmanager.exception.EmailAlreadyExistsException;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.UserMapper;
import com.taskmanager.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

        public UserResponseDto createUser(UserRequestDto request) {

                String normalizedEmail = request.getEmail()
                        .trim()
                        .toLowerCase(java.util.Locale.ROOT);

                if (userRepository.existsByEmail(normalizedEmail)) {
                        throw new EmailAlreadyExistsException(
                                "Email already registered: " + normalizedEmail
                        );
                }

                User user = UserMapper.toEntity(request);

                user.setEmail(normalizedEmail);

                String encodedPassword = passwordEncoder.encode(
                        request.getPassword()
                );

                user.setPasswordHash(encodedPassword);

                User savedUser = userRepository.save(user);

                return UserMapper.toResponseDto(savedUser);
        }

    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );

        return UserMapper.toResponseDto(user);
    }

    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(UserMapper::toResponseDto)
                .toList();
    }
}