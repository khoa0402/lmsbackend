package com.lms.dto;

import com.lms.entity.Manager;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManagerDTO {
    private Long id;
    private String email;
    private String name;
    private String password;
    private LocalDate dob; //date of birth
    private String phone;
    private String address;
    private String department;
    private String idNumber;

    public Manager toEntity(){
        return new Manager(this.id, this.email, this.name, this.password, this.dob, this.phone, this.address, this.department ,this.idNumber);
    }
}
