package com.jwt.rbac.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwt.rbac.dto.ApiResponse;
import com.jwt.rbac.service1.ProfileService;

@RestController
@RequiredArgsConstructor
public class ProfileController {

	private final ProfileService profileService;

	@GetMapping("/api/profile")
	public ApiResponse<Object> profile() {

		return new ApiResponse<>(true, "Profile fetched successfully", profileService.getProfile());

	}

}
