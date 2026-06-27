package com.jwt.rbac.service1.impl;

import com.jwt.rbac.dto.ProfileResponse;
import com.jwt.rbac.entity.User;
import com.jwt.rbac.repository.UserRepository;
import com.jwt.rbac.security.SecurityUtil;
import com.jwt.rbac.service1.ProfileService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

	private final UserRepository userRepository;

	@Override
	public ProfileResponse getProfile() {

		/*
		 * Authentication authentication =
		 * SecurityContextHolder.getContext().getAuthentication();
		 * 
		 * String email = authentication.getName();
		 */

		String email = SecurityUtil.getLoggedInUserEmail();
		User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

		return new ProfileResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());

	}

}