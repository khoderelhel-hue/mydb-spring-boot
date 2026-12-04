package com.ktu.mydb.repository;

import com.ktu.mydb.entity.Expenses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpensesRepository extends JpaRepository<Expenses, Integer>{
}
