package com.example.readminegeneratorreport.entity;

import lombok.Data;

@Data
public class TimeEntry {

    private String date;

    private String project;

    private String task;

    private String comment;

    private String hours;

    private String files;

}
