package com.rewards.service;

import com.rewards.dto.ResponseDTO;
import com.rewards.entity.Customer;
import com.rewards.entity.Transactions;
import com.rewards.repository.CustomerRepository;
import com.rewards.repository.TransactionRepository;
import com.rewards.service.impl.RewardServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RewardServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private RewardServiceImpl rewardService;

    @Test
    void getRewards_Success() {
        Customer customer = new Customer();
        customer.setId(101L);
        customer.setName("Aishwarya");
        Transactions transaction1 = new Transactions();
        transaction1.setId(1L);
        transaction1.setAmount(120.0);
        transaction1.setTransactionDate(LocalDate.now());
        Transactions transaction2 = new Transactions();
        transaction2.setId(2L);
        transaction2.setAmount(80.0);
        transaction2.setTransactionDate(LocalDate.now());
        when(customerRepository.findById(101L))
                .thenReturn(Optional.of(customer));
        when(transactionRepository
                .findByCustomerAndTransactionDateBetween(
                        any(Customer.class).getId(),
                        any(LocalDate.class),
                        any(LocalDate.class)))
                .thenReturn(List.of(transaction1, transaction2));
        ResponseDTO response =
                rewardService.getRewards(101L);
        assertNotNull(response);
        assertEquals(101L, response.getCustomerId());
        assertEquals("Aishwarya", response.getCustomerName());
        assertEquals(120, response.getTotalRewards());
    }

    @Test
    void getRewards_CustomerNotFound() {
        when(customerRepository.findById(101L))
                .thenReturn(Optional.empty());
        RuntimeException exception =
                assertThrows(
                        RuntimeException.class,
                        () -> rewardService.getRewards(101L)
                );
        assertEquals(
                "Customer not found",
                exception.getMessage()
        );
    }
}
