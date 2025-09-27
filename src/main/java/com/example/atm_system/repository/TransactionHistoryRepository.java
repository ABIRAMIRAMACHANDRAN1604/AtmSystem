package com.example.atm_system.repository;

import com.example.atm_system.model.BankAccount;
import com.example.atm_system.model.TransactionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    List<TransactionHistory> findTop5ByAccountOrderByTimestampDesc(BankAccount account);
}
