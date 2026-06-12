package com.rewards.controller;

import com.rewards.dto.ResponseDTO;
import com.rewards.service.RewardService;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private RewardService rewardService;

    @GetMapping("/{customerId}")
    public ResponseEntity<ResponseDTO> getRewards(@PathVariable @NotNull Long customerId) {


        return ResponseEntity.ok(rewardService.getRewards(customerId));
    }
}
