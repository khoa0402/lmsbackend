package com.lms.entity;

import com.lms.dto.EmployeeDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String name;
    private String password;
    private LocalDate dob; //date of birth
    private String phone;
    private String address;
    private String department;

    @Column(unique = true)
    private String idNumber;

    private Long managerId;

    public EmployeeDTO toDTO(){
        return new EmployeeDTO(this.id, this.email, this.name, this.password, this.dob, this.phone, this.address, this.department, this.idNumber, this.managerId);
    }
}
