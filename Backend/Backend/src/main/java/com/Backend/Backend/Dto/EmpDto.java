package com.Backend.Backend.Dto;


import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmpDto {

    private Long id; // For update

    private String employeeId; // Auto-generated

    private String name;

    private String mobile;

    private String email;

    private String nid;

    private LocalDate dateOfBirth;

    private String presentAddress;

    private String permanentAddress;

    private String gender;

    private String skills;

    private String highestEducation;

//    private String profileImagePath;
}
