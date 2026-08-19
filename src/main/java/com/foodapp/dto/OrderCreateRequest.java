package com.foodapp.dto;

import jakarta.validation.constraints.NotBlank;

public record OrderCreateRequest(
	@NotBlank String paymentMethod
) {
}
