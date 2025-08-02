package com.crio.coderhack.dto;

import java.util.Set;

public record UserResponse (
    String userId,
    String userName,
    int score,
    Set<String> badges
    )
{}
