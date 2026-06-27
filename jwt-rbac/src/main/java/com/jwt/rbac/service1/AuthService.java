package com.jwt.rbac.service1;

import com.jwt.rbac.dto.LoginRequest;
import com.jwt.rbac.dto.LoginResponse;
import com.jwt.rbac.dto.ProfileResponse;
import com.jwt.rbac.dto.RegisterRequest;

public interface AuthService {

    void registerCustomer(RegisterRequest request);

    void registerAdmin(RegisterRequest request);
    
    LoginResponse login(LoginRequest request);
    
    ProfileResponse getProfile();
    
    

}