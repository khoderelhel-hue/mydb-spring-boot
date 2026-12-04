package com.ktu.mydb.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Date;

@Entity
@Table(name = "employees")
public class Employees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer employeeid;

    @Column
    private String firstname;

    @Column
    private Date hiredate;

    @Column
    private BigDecimal hourlypay;

    @Column
    private String job;

    @Column
    private String lastname;

    @Column
    private BigDecimal salary;

    @Column
    private Integer supervisorid;


    public Employees(Integer employeeid, String firstname, Date hiredate, BigDecimal hourlypay, String job, String lastname, BigDecimal salary, Integer supervisorid) {
        this.employeeid = employeeid;
        this.firstname = firstname;
        this.hiredate = hiredate;
        this.hourlypay = hourlypay;
        this.job = job;
        this.lastname = lastname;
        this.salary = salary;
        this.supervisorid = supervisorid;
    }

    public Employees() {
    }

    public Integer getEmployeeid() {
        return employeeid;
    }

    public void setEmployeeid(Integer employeeid) {
        this.employeeid = employeeid;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public Date getHiredate() {
        return hiredate;
    }

    public void setHiredate(Date hiredate) {
        this.hiredate = hiredate;
    }

    public BigDecimal getHourlypay() {
        return hourlypay;
    }

    public void setHourlypay(BigDecimal hourlypay) {
        this.hourlypay = hourlypay;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public Integer getSupervisorid() {
        return supervisorid;
    }

    public void setSupervisorid(Integer supervisorid) {
        this.supervisorid = supervisorid;
    }
}
