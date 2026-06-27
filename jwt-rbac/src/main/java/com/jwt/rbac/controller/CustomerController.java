package com.jwt.rbac.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.jwt.rbac.dto.ApiResponse;
import com.jwt.rbac.service1.ProfileService;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {

	private final ProfileService profileService;

	@GetMapping("/profile")
	@PreAuthorize("hasRole('CUSTOMER')")
	public ApiResponse<Object> profile() {

		return new ApiResponse<>(true, "Customer profile", profileService.getProfile());

	}

}