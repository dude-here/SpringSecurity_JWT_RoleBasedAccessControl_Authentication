package com.jwt.rbac.exception;

import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import com.jwt.rbac.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiResponse<String> handleBusinessException(BusinessException ex) {

		return ApiResponse.<String>builder().success(false).message(ex.getMessage()).build();
	}

	/*
	 * 
	 * @ExceptionHandler(MethodArgumentNotValidException.class) public
	 * ResponseEntity<ApiResponse<Object>> handleValidationException(
	 * MethodArgumentNotValidException ex) {
	 * 
	 * String message = ex.getBindingResult() .getFieldError() .getDefaultMessage();
	 * 
	 * return ResponseEntity .status(HttpStatus.BAD_REQUEST) .body(new
	 * ApiResponse<>( false, message, null )); }
	 * 
	 * 
	 * 
	 * 
	 * @ExceptionHandler(Exception.class) public ResponseEntity<ApiResponse<Object>>
	 * handleException( Exception ex) {
	 * 
	 * return ResponseEntity .status(HttpStatus.INTERNAL_SERVER_ERROR) .body(new
	 * ApiResponse<>( false, "Something went wrong", null )); }
	 */
}