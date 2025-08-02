package com.crio.coderhack.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record UpdateScoreRequest (@Min(0) @Max(100) int score){
    
}
