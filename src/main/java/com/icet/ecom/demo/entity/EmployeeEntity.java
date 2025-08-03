package com.icet.ecom.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "Employee")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long nic;
    private String name;
    private String adderess;
    private String gender;
    private String specialization;
    private String email;
    private Integer phoneNumber;
    private String password;
}

