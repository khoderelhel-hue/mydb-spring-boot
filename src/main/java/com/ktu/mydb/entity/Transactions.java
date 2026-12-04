package com.ktu.mydb.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Date;

@Entity
@Table(name = "transactions")
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer transaction_id;

    @Column
    private Date orderdate;

    @ManyToOne
    @JoinColumn(name = "customerid")
    private Customer customer;

    @Column
    private BigDecimal amount;


    public Transactions(Integer transaction_id, Date orderdate, Customer customer, BigDecimal amount) {
        this.transaction_id = transaction_id;
        this.orderdate = orderdate;
        this.customer = customer;
        this.amount = amount;
    }

    public Transactions() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getOrderdate() {
        return orderdate;
    }

    public void setOrderdate(Date orderdate) {
        this.orderdate = orderdate;
    }

    public Integer getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(Integer transaction_id) {
        this.transaction_id = transaction_id;
    }
}
