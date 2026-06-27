package com.jwt.rbac.exception;

public class BusinessException extends RuntimeException {

	public BusinessException(String message) {
		super(message);
	}
}