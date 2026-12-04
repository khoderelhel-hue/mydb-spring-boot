package com.ktu.mydb.repository;

import com.ktu.mydb.entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeesRepository extends JpaRepository<Employees, Integer>{
}
