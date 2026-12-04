package com.ktu.mydb.service;

import com.ktu.mydb.entity.Employees;
import com.ktu.mydb.repository.EmployeesRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeesService {
    private final EmployeesRepository employeesRepository;

    public EmployeesService(EmployeesRepository employeesRepository){
        this.employeesRepository = employeesRepository;
    }
    public List<Employees> getAllEmployees(){
        return employeesRepository.findAll();
    }
    public Optional<Employees> getEmployeeById(Integer Id){
        return employeesRepository.findById(Id);
    }
    public Employees saveEmployee(Employees employees){
        if (employees.getSalary() == null ||
            employees.getSalary().compareTo(BigDecimal.ZERO) < 0 ||
            employees.getHourlypay() == null ||
            employees.getHourlypay().compareTo(BigDecimal.ZERO) < 0
        ){
            throw new IllegalArgumentException("sayilar 0 dan küçük veya null olamaz");
        }
        return employeesRepository.save(employees);
    }
}
