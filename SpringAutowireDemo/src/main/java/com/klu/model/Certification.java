package com.klu.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Spring Boot Certification";
    private String dateOfCompletion = "2026-03-01";

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDateOfCompletion() {
        return dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification ID: " + id +
                "\nCertification Name: " + name +
                "\nDate Of Completion: " + dateOfCompletion;
    }
}