package com.rewards.repository;


import com.rewards.entity.Customer;
import com.rewards.entity.Transactions;
import jakarta.transaction.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Test
    void shouldFindTransactionsBetweenDates() {
        Customer customer = new Customer();
        customer.setId(101L);
        customer.setName("Aishwarya");
        customerRepository.save(customer);

        Transactions transaction = new Transactions();
        transaction.setId(1L);
        transaction.setAmount(120.0);
        transaction.setTransactionDate(
                LocalDate.now().minusDays(10));
        transaction.setCustomer(customer);
        transactionRepository.save(transaction);
        List<Transactions> transactions = transactionRepository
                        .findByCustomerAndTransactionDateBetween(customer.getId(),
                                LocalDate.now().minusMonths(1),
                                LocalDate.now());
        assertEquals(1, transactions.size());
        assertEquals(120.0, transactions.get(0).getAmount());
    }

    @Test
    void shouldReturnEmptyListWhenNoTransactionsExist() {
        Customer customer = new Customer();
        customer.setId(101L);
        customer.setName("Aishwarya");
        customerRepository.save(customer);
        List<Transactions> transactions =
                transactionRepository
                        .findByCustomerAndTransactionDateBetween(
                                customer.getId(),
                                LocalDate.now().minusMonths(1),
                                LocalDate.now());
        assertTrue(transactions.isEmpty());
    }
}
