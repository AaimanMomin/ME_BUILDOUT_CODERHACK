package com.crio.coderhack.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest (
    @NotBlank String userId,
    String userName)
    
{}
