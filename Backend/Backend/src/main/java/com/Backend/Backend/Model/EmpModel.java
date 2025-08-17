package com.Backend.Backend.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmpModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id", nullable = false, unique = true, length = 8)
    private String employeeId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 11)
    private String mobile;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String nid;

    @Column(nullable = false)
    private LocalDate dateOfBirth;


    @Column(length = 200)
    private String presentAddress;


    @Column(length = 200)
    private String permanentAddress;

    @Column(nullable = false)
    private String gender;


    private String skills;

    @Column(nullable = false)
    private String highestEducation;


    private String profileImagePath;
}
