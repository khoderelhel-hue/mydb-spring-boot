package com.ktu.mydb.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id //pk yaptı
    @GeneratedValue(strategy = GenerationType.IDENTITY) //artmasını sağladı
    @Column(name = "customerid")
    private Integer customerid;

    @Column
    private String email;

    @Column
    private String firstname;

    @Column
    private String lastname;

    @Column
    private Integer referralid;

    public Customer(Integer customerid, String email, String firstname, String lastname, Integer referralid) {
        this.customerid = customerid;
        this.email = email;
        this.firstname = firstname;
        this.lastname = lastname;
        this.referralid = referralid;
    }

    public Customer() {
    }


    public Integer getCustomerid() {
        return customerid;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public Integer getReferralid() {
        return referralid;
    }

    public void setCustomerid(Integer customerid) {
        this.customerid = customerid;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setReferralid(Integer referralid) {
        this.referralid = referralid;
    }


}
