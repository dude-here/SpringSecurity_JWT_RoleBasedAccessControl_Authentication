package com.jwt.rbac.service1.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jwt.rbac.constants.AppConstants;
import com.jwt.rbac.dto.LoginRequest;
import com.jwt.rbac.dto.LoginResponse;
import com.jwt.rbac.dto.ProfileResponse;
import com.jwt.rbac.dto.RegisterRequest;
import com.jwt.rbac.entity.User;
import com.jwt.rbac.enums.Role;
import com.jwt.rbac.exception.BusinessException;
import com.jwt.rbac.jwt.JwtUtil;
import com.jwt.rbac.repository.UserRepository;
import com.jwt.rbac.security.CustomUserDetails;
import com.jwt.rbac.security.CustomUserDetailsService;
import com.jwt.rbac.security.SecurityUtil;
import com.jwt.rbac.service1.AuthService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final AuthenticationManager authenticationManager;

	private final JwtUtil jwtUtil;

	@Override
	public void registerCustomer(RegisterRequest request) {

		register(request, Role.ROLE_CUSTOMER);

	}

	@Override
	public void registerAdmin(RegisterRequest request) {

		register(request, Role.ROLE_ADMIN);

	}

	// REGISTER RPOCESS for both CUSTOMER AND ADMIN BUT WITH OWN DIFFERRENT ROLES ONLY
	private void register(RegisterRequest request, Role role) {

		if (userRepository.existsByEmail(request.getEmail())) {

			throw new BusinessException(AppConstants.EMAIL_ALREADY_EXISTS);

		}//iF

		User user = new User();

		user.setName(request.getName());

		user.setEmail(request.getEmail());

		user.setPassword(passwordEncoder.encode(request.getPassword()));

		user.setRole(role);

		userRepository.save(user);

		log.info("\n\n:---->> "+ "User registered successfully : {}", request.getEmail());

	}

	// LOGIN METHOD FOR BOTH ROLES ADMIN AND CUSTOMER WITH DATABASE VERIFICATION
	@Override
	public LoginResponse login(LoginRequest request) {

		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

		User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new BusinessException("User not found"));

		String token = jwtUtil.generateToken(user);
		
		//USER
		return new LoginResponse(user.getId(), user.getName(), user.getEmail(), user.getRole(), token , AppConstants.BEARER);

	}

	@Override
	public ProfileResponse getProfile() {

		String email = SecurityUtil.getLoggedInUserEmail();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new BusinessException("User not found"));

		return new ProfileResponse(

				user.getId(),

				user.getName(),

				user.getEmail(),

				user.getRole()

		);

	}

}