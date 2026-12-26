package com.restroone.dto;

//DTO matlab wo data jo user se aata hai.

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record MenuItemRequest(
		@NotBlank String name, // khali nahi
		@NotNull @Positive BigDecimal price, // 0 se bada
		boolean veg, @NotNull Long categoryId) { // kis category ka
}