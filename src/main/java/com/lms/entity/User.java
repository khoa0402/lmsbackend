package com.lms.entity;

import com.lms.dto.Roles;
import com.lms.dto.UserDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String name;
    private String password;
    private Roles role;
    private Long profileId;

    public UserDTO toDTO(){
        return new UserDTO(this.id, this.email, this.name, this.password, this.role, this.profileId);
    }
}
