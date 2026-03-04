package com.example.readminegeneratorreport.mapper;

import com.example.readminegeneratorreport.dto.PatternDto;
import com.example.readminegeneratorreport.dto.ReportDto;
import com.example.readminegeneratorreport.entity.Pattern;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface ReportMapper {

    PatternDto patternToPatternDto(Pattern pattern);
    
    ReportDto patternToReportDto(Pattern pattern);

    Pattern reportDtoToPattern(ReportDto reportDto);

    default LocalDate stringToLocalDate(String string) {
        return LocalDate.parse(string, DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    default byte[] multipartToBytes(MultipartFile file) throws IOException {
        return file.getBytes();
    }

}
