package com.example.TP1.dto;

import com.example.TP1.entity.AppUser;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AuthResponse {
    private final String token;
    private final AppUser user;
}