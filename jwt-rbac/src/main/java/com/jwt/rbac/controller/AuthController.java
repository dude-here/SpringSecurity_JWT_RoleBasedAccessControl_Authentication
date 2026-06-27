package com.jwt.rbac.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.jwt.rbac.constants.*;
import com.jwt.rbac.dto.ApiResponse;
import com.jwt.rbac.dto.LoginRequest;
import com.jwt.rbac.dto.LoginResponse;
import com.jwt.rbac.dto.RegisterRequest;
import com.jwt.rbac.service1.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@PostMapping("/register/customer")
	public ApiResponse<Object> registerCustomer(@Valid @RequestBody RegisterRequest request) {

		authService.registerCustomer(request);

		return new ApiResponse<>(true, AppConstants.CUSTOMER_REGISTERED, null);

	}

	@PostMapping("/register/admin")
	public ApiResponse<Object> registerAdmin(@Valid @RequestBody RegisterRequest request) {

		authService.registerAdmin(request);

		return new ApiResponse<>(true, AppConstants.ADMIN_REGISTERED, null);

	}
	
	@PostMapping("/login")
	public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

		return new ApiResponse<>(true, AppConstants.LOGIN_SUCCESS, authService.login(request));

	}

}