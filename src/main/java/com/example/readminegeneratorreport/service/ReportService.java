package com.example.readminegeneratorreport.service;

import com.example.readminegeneratorreport.dto.ReportDto;
import org.springframework.core.io.Resource;

public interface ReportService {

    Resource generateReport(ReportDto reportDto);

}
