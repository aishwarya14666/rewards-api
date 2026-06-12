package com.rewards.integration;

import com.rewards.entity.Customer;
import com.rewards.entity.Transactions;
import com.rewards.repository.CustomerRepository;
import com.rewards.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RewardsIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @BeforeEach
    void setUp() {
        transactionRepository.deleteAll();
        customerRepository.deleteAll();
        Customer customer = new Customer();
        customer.setId(101L);
        customer.setName("Aishwarya");
        customerRepository.save(customer);
        Transactions transaction = new Transactions();
        transaction.setId(1L);
        transaction.setAmount(120.0);
        transaction.setTransactionDate(LocalDate.now());
        transaction.setCustomer(customer);
        transactionRepository.save(transaction);

    }

    @Test
    void shouldReturnRewardsForCustomer() throws Exception {
        mockMvc.perform(get("/api/rewards/101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerId").value(101))
                .andExpect(jsonPath("$.customerName").value("Aishwarya"))
                .andExpect(jsonPath("$.totalRewards").value(90));
    }

    @Test
    void shouldReturnNotFoundWhenCustomerDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/rewards/999"))
                .andExpect(status().isNotFound());

    }
}
