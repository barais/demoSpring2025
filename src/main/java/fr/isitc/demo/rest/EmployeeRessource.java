package fr.isitc.demo.rest;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import fr.isitc.demo.domain.Employee;
import fr.isitc.demo.dto.EmployeeDto;
import fr.isitc.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/employee")
public class EmployeeRessource {

    EmployeeService serv;
    public EmployeeRessource(EmployeeService serv ){
        this.serv = serv;
    }
    

    @GetMapping(path="/all", produces = "application/json")
    public List<EmployeeDto> getAll(){
        List<Employee> emps = this.serv.getAll();
        List<EmployeeDto> dtos = emps.stream().map(e -> {
            EmployeeDto dto = new EmployeeDto();
            dto.setName(e.getName());
            if(e.getDepartment() != null){
                dto.setDepartmentName(e.getDepartment().getName());
            }
            return dto;
        }).toList();
        return dtos;
    }


}
