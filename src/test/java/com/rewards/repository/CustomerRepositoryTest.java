package com.rewards.repository;

import com.rewards.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.hibernate.validator.internal.util.Contracts.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void shouldFindCustomerById() {
        Customer customer = new Customer();
        customer.setId(101L);
        customer.setName("Aishwarya");
        customerRepository.save(customer);
        Optional<Customer> result =
                customerRepository.findById(101L);
        assertTrue(result.isPresent());
        assertEquals(
                "Aishwarya",
                result.get().getName());
}
}
