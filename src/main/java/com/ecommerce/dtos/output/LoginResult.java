package com.ecommerce.dtos.output;

public record LoginResult (
		LoginDTO loginDTO,
		String refreshToken
		) {}
