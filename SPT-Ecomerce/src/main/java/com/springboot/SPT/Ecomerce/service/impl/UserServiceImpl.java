package com.springboot.SPT.Ecomerce.service.impl;

import com.springboot.SPT.Ecomerce.dto.LoginRequest;
import com.springboot.SPT.Ecomerce.dto.Response;
import com.springboot.SPT.Ecomerce.dto.UserDto;
import com.springboot.SPT.Ecomerce.entity.User;
import com.springboot.SPT.Ecomerce.enums.UserRole;
import com.springboot.SPT.Ecomerce.exception.InvalidCredentialException;
import com.springboot.SPT.Ecomerce.exception.NotFoundException;
import com.springboot.SPT.Ecomerce.respository.UserRepository;
import com.springboot.SPT.Ecomerce.security.JwrUtils;
import com.springboot.SPT.Ecomerce.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwrUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    public Response registerUser(UserDto registrationRequest) {
        if (userRepository.findByEmail(registrationRequest.getEmail()).isPresent()) {
            throw new InvalidCredentialException("Email is already registered");
        }

        UserRole role = UserRole.USER;
        if (registrationRequest.getRole() != null && registrationRequest.getRole().equalsIgnoreCase("ADMIN")) {
            role = UserRole.ADMIN;
        }

        User user = User.builder()
                .name(registrationRequest.getName())
                .email(registrationRequest.getEmail())
                .password(passwordEncoder.encode(registrationRequest.getPassword()))
                .phoneNumber(registrationRequest.getPhoneNumber())
                .role(role)
                .build();

        userRepository.save(user);

        return Response.builder()
                .status(200)
                .message("User registered successfully")
                .build();
    }

    @Override
    public Response loginUser(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new NotFoundException("Email not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new InvalidCredentialException("Password does not match");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
        );

        String token = jwtUtils.generateToken(user.getEmail());

        return Response.builder()
                .status(200)
                .message("User successfully logged in")
                .token(token)
                .role(user.getRole().name())
                .expirationTime("6 Months")
                .build();
    }

    @Override
    public Response getMyInfo(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));

        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setName(user.getName());
        userDto.setPhoneNumber(user.getPhoneNumber());
        userDto.setRole(user.getRole().name());

        return Response.builder()
                .status(200)
                .message("User found")
                .user(userDto)
                .build();
    }
}
