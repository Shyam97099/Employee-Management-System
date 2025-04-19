package com.employee.repository;

import com.employee.model.entity.EmployeeBE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IEmployeeRepository extends JpaRepository<EmployeeBE, Long> {
//Optional<EmployeeBE> findByEmailAddress(String emailAddress);
boolean existsByEmailAddress(String emailAddress);
}
