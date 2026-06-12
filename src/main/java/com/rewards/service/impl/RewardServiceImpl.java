package com.rewards.service.impl;

import com.rewards.dto.ResponseDTO;
import com.rewards.entity.Customer;
import com.rewards.entity.Transactions;
import com.rewards.exception.CustomerNotFoundException;
import com.rewards.repository.CustomerRepository;
import com.rewards.repository.TransactionRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RewardServiceImpl {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public RewardServiceImpl(CustomerRepository customerRepository, TransactionRepository transactionRepository) {
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    public int calculateRewardPoints(
            double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Amount cannot be negative"
            );
        }
        int rewardPoints = 0;
        if (amount > 100) {
            rewardPoints +=
                    (amount - 100) * 2;
            rewardPoints += 50;
        } else if (amount > 50) {
            rewardPoints +=
                    (amount - 50);
        }
        return rewardPoints;
    }

    public ResponseDTO getRewards(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found:"+ customerId));
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusMonths(3);
        List<Transactions> transactions =
                transactionRepository
                        .findByCustomerAndTransactionDateBetween(
                                customerId,
                                startDate,
                                endDate);
        Map<String, Integer> monthlyRewards = new HashMap<>();
        int totalRewards = 0;
        for (Transactions transaction : transactions) {
            int rewardPoints =
                    calculateRewardPoints(
                            transaction.getAmount());
            String month =
                    transaction.getTransactionDate()
                            .getMonth()
                            .toString();
            monthlyRewards.put(
                    month,
                    monthlyRewards.getOrDefault(month, 0)
                            + rewardPoints);
            totalRewards += rewardPoints;
        }
        ResponseDTO response = new ResponseDTO();
        response.setCustomerId(customer.getId());
        response.setCustomerName(customer.getName());
        response.setMonthlyRewards(monthlyRewards);
        response.setTotalRewards(totalRewards);
        return response;
    }
}