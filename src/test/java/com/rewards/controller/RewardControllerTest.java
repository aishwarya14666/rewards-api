package com.rewards.controller;

import com.rewards.dto.ResponseDTO;
import com.rewards.service.RewardService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RewardControllerTest {
    @Mock
    private RewardService rewardService;

    @InjectMocks
    private RewardController rewardController;

    @Test
    void shouldReturnRewardDetails() {
        Map<String, Integer> monthlyRewards = new HashMap<>();
        monthlyRewards.put("JUNE", 270);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setCustomerId(101L);
        responseDTO.setCustomerName("Aishwarya");
        responseDTO.setMonthlyRewards(monthlyRewards);
        responseDTO.setTotalRewards(270);
        when(rewardService.getRewards(101L))
                .thenReturn(responseDTO);
        ResponseEntity<ResponseDTO> response =
                rewardController.getRewards(101L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        assert response.getBody() != null;
        assertEquals(101L,
                response.getBody().getCustomerId());
        assertEquals("Aishwarya",
                response.getBody().getCustomerName());
        assertEquals(270,
                response.getBody().getTotalRewards());
    }
}

