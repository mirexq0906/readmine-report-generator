package com.example.readminegeneratorreport.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity
@Data
public class Pattern {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Transient
    private String patternName;

    private String login;

    private String password;

    private String fio;

    private String contractNumber;

    private LocalDate contractDate;

    private String departmentCode;

    private String position;

    private String supervisorFio;

    private String supervisorPosition;

    public String getPatternName() {
        return id + "-" + fio + "-" + LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyy"));
    }

}
