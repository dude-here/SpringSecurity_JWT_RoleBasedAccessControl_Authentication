package com.jwt.rbac.service1;

import com.jwt.rbac.dto.RegisterRequest;
import com.jwt.rbac.dto.RegisterResponse;

public interface UserService {

    RegisterResponse register(RegisterRequest request);
}