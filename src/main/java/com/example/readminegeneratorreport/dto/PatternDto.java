package com.example.readminegeneratorreport.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PatternDto {

    private Long id;
    private String patternName;

}
