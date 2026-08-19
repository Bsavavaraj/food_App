package com.foodapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CartUpdateRequest(
    @NotNull Long cartItemId,
    @Min(1) Integer quantity
) {}
