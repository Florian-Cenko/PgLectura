package com.floriancenko.pglectura.service;

import com.floriancenko.pglectura.dto.LoginRequest;
import com.floriancenko.pglectura.dto.UserResponse;
import com.floriancenko.pglectura.exception.InvalidCredentialsException;
import com.floriancenko.pglectura.model.User;
import com.floriancenko.pglectura.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse login(LoginRequest loginRequest) {

        String emailCheck = loginRequest.getEmail().trim().toLowerCase();
        User user = userRepository.findByEmail(emailCheck)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid Email or Password"));

           boolean isMatch =  passwordEncoder.matches(loginRequest.getPassword(),user.getPasswordHash());
           if(!isMatch){
               throw new InvalidCredentialsException("Invalid Email or Password");
           }
        UserResponse  userResponse = new UserResponse();
           userResponse.setId(user.getId());
           userResponse.setUsername(user.getUsername());
           userResponse.setEmail(user.getEmail());
           userResponse.setCreatedAt(user.getCreatedAt());

           return userResponse;

    }
}
