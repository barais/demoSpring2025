package fr.isitc.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.isitc.demo.domain.Employee;

@Repository
public interface EmployeeRpository extends JpaRepository<Employee, Long> {

    
    
}
