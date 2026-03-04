package com.example.readminegeneratorreport.service;

import com.example.readminegeneratorreport.dto.PatternDto;
import com.example.readminegeneratorreport.dto.ReportDto;
import com.example.readminegeneratorreport.entity.Pattern;

import java.util.List;

public interface PatternService {

    List<PatternDto> getAllPatterns();

    void savePattern(ReportDto reportDto);

    ReportDto selectPattern(Long patternId);

}
