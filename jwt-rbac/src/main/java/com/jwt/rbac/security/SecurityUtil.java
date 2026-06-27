package com.jwt.rbac.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUtil {

	private SecurityUtil() {
	}

	public static String getLoggedInUserEmail() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		return authentication.getName();

	}

}