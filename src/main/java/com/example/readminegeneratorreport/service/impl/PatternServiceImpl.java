package com.example.readminegeneratorreport.service.impl;

import com.example.readminegeneratorreport.dto.PatternDto;
import com.example.readminegeneratorreport.dto.ReportDto;
import com.example.readminegeneratorreport.entity.Pattern;
import com.example.readminegeneratorreport.exception.EntityNotFoundException;
import com.example.readminegeneratorreport.mapper.ReportMapper;
import com.example.readminegeneratorreport.repository.PatternRepository;
import com.example.readminegeneratorreport.service.PatternService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatternServiceImpl implements PatternService {

    private final PatternRepository patternRepository;
    private final ReportMapper reportMapper;

    @Override
    public List<PatternDto> getAllPatterns() {
        return patternRepository.findAll().stream()
                .map(reportMapper::patternToPatternDto)
                .toList();
    }

    @Override
    public void savePattern(ReportDto reportDto) {
        patternRepository.save(reportMapper.reportDtoToPattern(reportDto));
    }

    @Override
    public ReportDto selectPattern(Long patternId) {
        Pattern pattern = patternRepository.findById(patternId)
                .orElseThrow(() -> new EntityNotFoundException("Шаблон не найден"));


        return reportMapper.patternToReportDto(pattern);
    }

}
