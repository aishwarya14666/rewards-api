package com.rewards.repository;



import com.rewards.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions,Long> {

    List<Transactions> findByCustomerAndTransactionDateBetween(
            Long customerId,
            LocalDate startDate,
            LocalDate endDate
    );
}
