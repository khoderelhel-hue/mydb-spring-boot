package com.ktu.mydb.service;

import com.ktu.mydb.entity.Expenses;
import com.ktu.mydb.repository.ExpensesRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ExpensesService {
    private final ExpensesRepository expensesRepository;

    public ExpensesService(ExpensesRepository expensesRepository){
        this.expensesRepository = expensesRepository;
    }
    public List<Expenses> getAllExpenses(){ return expensesRepository.findAll(); }
    public Optional<Expenses> getExpensesById(Integer id) { return  expensesRepository.findById(id); }
    public Expenses saveExpenses(Expenses expenses){
        if (expenses.getExpense_total() == null || expenses.getExpense_total().compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("toplam gider 0'dan küçük veya null olamaz");
        }
        return expensesRepository.save(expenses);
    }
}
