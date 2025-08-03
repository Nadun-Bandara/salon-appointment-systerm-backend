package com.icet.ecom.demo.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {
    private Long nic;
    private String name;
    private String adderess;
    private String gender;
    private String specialization;
    private String email;
    private Integer phoneNumber;
    private String password;
}
