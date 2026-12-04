package com.ktu.mydb.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "expenses")
public class Expenses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer expense_id;

    @Column
    private String expense_name;

    @Column
    private BigDecimal expense_total;


    public Expenses(Integer expenses_id, String expense_name, BigDecimal expense_total) {
        this.expense_id = expenses_id;
        this.expense_name = expense_name;
        this.expense_total = expense_total;
    }

    public Expenses() {
    }

    public Integer getExpense_id() {
        return expense_id;
    }

    public void setExpense_id(Integer expense_id) {
        this.expense_id = expense_id;
    }

    public BigDecimal getExpense_total() {
        return expense_total;
    }

    public void setExpense_total(BigDecimal expense_total) {
        this.expense_total = expense_total;
    }

    public String getExpense_name() {
        return expense_name;
    }

    public void setExpense_name(String expense_name) {
        this.expense_name = expense_name;
    }
}
