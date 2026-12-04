package com.ktu.mydb.service;

import com.ktu.mydb.entity.Transactions;
import com.ktu.mydb.repository.TransactionsRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionsService {
    private final TransactionsRepository transactionsRepository;

    public TransactionsService(TransactionsRepository transactionsRepository){
        this.transactionsRepository = transactionsRepository;
    }

    public List<Transactions> getAllTransactions(){
        return transactionsRepository.findAll();
    }
    public Optional<Transactions> getTransactionById(Integer id){
        return transactionsRepository.findById(id);
    }
    public Transactions saveTransaction(Transactions transactions){
        if (transactions.getAmount() == null ||
            transactions.getAmount().compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Amount 0'dan küçük veya null olamaz");
        }
        return transactionsRepository.save(transactions);
    }
}
