package com.jwt.rbac.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.jwt.rbac.dto.ApiResponse;
import com.jwt.rbac.service1.ProfileService;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

	private final ProfileService profileService;

	@GetMapping("/profile")
	@PreAuthorize("hasRole('ADMIN')")
	public ApiResponse<Object> profile() {

		return new ApiResponse<>(true, "Admin profile", profileService.getProfile());

	}

}