package com.jwt.rbac.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Data
@Builder
@Getter
@AllArgsConstructor
public class ApiResponse<T> {

	private boolean success;

	private String message;

	private T data;
}
