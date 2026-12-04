package com.ktu.mydb.repository;

import com.ktu.mydb.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionsRepository extends JpaRepository<Transactions, Integer>{
}
