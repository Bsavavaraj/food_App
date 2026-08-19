package com.foodapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CartAddRequest(
	@NotNull Long foodId,
	@Min(1) Integer quantity
) {
}
