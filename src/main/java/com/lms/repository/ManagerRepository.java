package com.lms.repository;

import com.lms.dto.ManagerDropdown;
import com.lms.entity.Manager;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ManagerRepository extends CrudRepository<Manager, Long> {
    Optional<Manager> findByEmail(String email);
    Optional<Manager> findByIdNumber(String idNumber);

    @Query("SELECT m.id AS id, m.name AS name FROM Manager m")
    List<ManagerDropdown> findAllManagerDropdowns();
}
