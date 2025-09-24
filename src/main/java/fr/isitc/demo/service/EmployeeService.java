package fr.isitc.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.isitc.demo.domain.Employee;
import fr.isitc.demo.repository.EmployeeRpository;

@Service
public class EmployeeService {

EmployeeRpository emprepo ;
    public EmployeeService(EmployeeRpository emprepo){
        this.emprepo =emprepo;
    }

    public List<Employee> getAll(){
        return this.emprepo.findAll();
    }

    
}
