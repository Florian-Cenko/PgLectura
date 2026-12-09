package com.floriancenko.pglectura.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class AuthResponse {

    private String token;
    private UserResponse user;
    private Instant expiresAt;
}
