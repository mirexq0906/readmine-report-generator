package com.example.readminegeneratorreport.dto;

import com.example.readminegeneratorreport.dto.validation.FileRequired;
import com.example.readminegeneratorreport.enums.MonthDirection;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class ReportDto {

    @NotBlank(message = "Поле обязательно для заполнения")
    private String login;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String password;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String fio;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String contractNumber;

    @NotNull(message = "Поле обязательно для заполнения")
    private LocalDate contractDate;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String departmentCode;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String position;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String supervisorFio;

    @NotBlank(message = "Поле обязательно для заполнения")
    private String supervisorPosition;

    @FileRequired
    private MultipartFile signImage;

    private MonthDirection monthDirection = MonthDirection.CURRENT;

    public String getReportMonthName() {
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "январь");
        map.put(2, "февраль");
        map.put(3, "март");
        map.put(4, "апрель");
        map.put(5, "май");
        map.put(6, "июнь");
        map.put(7, "июль");
        map.put(8, "август");
        map.put(9, "сентябрь");
        map.put(10, "октябрь");
        map.put(11, "ноябрь");
        map.put(12, "декабрь");

        return map.get(LocalDate.now().getMonthValue());
    }

    public String getReportYear() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy"));
    }

    public String getReportDate() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public String getContractDateFormatted() {
        if (contractDate == null) {
            return null;
        }
        return contractDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public String getContractDateIso() {
        return contractDate != null ? contractDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
    }

}
