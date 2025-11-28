package com.example.tp3.Repo;

import com.example.tp3.Entity.AppUser;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AuthResponse {

    private final String token;
    private final AppUser user;
}
