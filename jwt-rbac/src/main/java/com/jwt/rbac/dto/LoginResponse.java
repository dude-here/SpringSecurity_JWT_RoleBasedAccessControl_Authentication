package com.jwt.rbac.dto;


import com.jwt.rbac.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {

    private Long userId;

    private String name;

    private String email;

    private Role role;

    private String token;

    private String tokenType;

}