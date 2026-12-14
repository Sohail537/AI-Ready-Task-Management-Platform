package com.taskmanager.service;

import com.taskmanager.dto.request.UserRequestDto;
import com.taskmanager.dto.response.UserResponseDto;
import com.taskmanager.entity.Role;
import com.taskmanager.entity.User;
import com.taskmanager.exception.EmailAlreadyExistsException;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.UserMapper;
import com.taskmanager.repository.RoleRepository;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.security.RoleNames;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class UserService {

        private final UserRepository userRepository;
        private final RoleRepository roleRepository;
        private final PasswordEncoder passwordEncoder;

        public UserService(
                        UserRepository userRepository,
                        RoleRepository roleRepository,
                        PasswordEncoder passwordEncoder) {

                this.userRepository = userRepository;
                this.roleRepository = roleRepository;
                this.passwordEncoder = passwordEncoder;
        }

        public UserResponseDto createUser(UserRequestDto request) {
                String normalizedEmail = request.getEmail()
                                .trim()
                                .toLowerCase();

                if (userRepository.existsByEmail(normalizedEmail)) {
                        throw new EmailAlreadyExistsException(
                                        "User already exists with this email");
                }

                Role userRole = roleRepository.findByName(RoleNames.ROLE_USER)
                                .orElseThrow(() -> new IllegalStateException(
                                                "Default ROLE_USER has not been initialized"));

                User user = UserMapper.toEntity(request);

                user.setEmail(normalizedEmail);

                user.setPasswordHash(
                                passwordEncoder.encode(request.getPassword()));

                user.setRoles(Set.of(userRole));

                User savedUser = userRepository.save(user);

                return UserMapper.toResponseDto(savedUser);
        }

        public UserResponseDto getUserById(Long id) {
                User user = userRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "User not found with id: " + id));

                return UserMapper.toResponseDto(user);
        }

        public List<UserResponseDto> getAllUsers() {
                List<User> users = userRepository.findAll();

                return users.stream()
                                .map(UserMapper::toResponseDto)
                                .toList();
        }
}