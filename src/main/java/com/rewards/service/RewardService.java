package com.rewards.service;

import com.rewards.dto.ResponseDTO;
import org.springframework.http.ResponseEntity;

public interface RewardService {

    public ResponseDTO getRewards(Long customerId);
}
