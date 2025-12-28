package com.example.hospitalManagmentSystem.dto;

import lombok.Data;

@Data
public class PatientInfoC {

    private final Long id;
    private final String name;


    public PatientInfoC(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
