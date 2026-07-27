
package org.example.samrky.MiddlewareService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.samrky.RewardService.RewardReqDto;
import org.example.samrky.RewardService.RewardResDto;
import org.example.samrky.RewardService.RewardService;
import org.example.samrky.SessionService.SessionReqDto;
import org.example.samrky.SessionService.SessionResDto;
import org.example.samrky.SessionService.SessionService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MiddlewareService {

    private final SessionService sessionService;
    private final RewardService rewardService;

    public MiddlewareResponse receiveData(MiddlewareRequest request) {

        log.info("==========================================");
        log.info("MIDDLEWARE SERVICE");
        log.info("Machine Id : {}", request.getMachineId());
        log.info("Barcode : {}", request.getBarcode());

        // Step 1 : Validate Request
        log.info("Payload Validation Completed");

        // Step 2 : Create / Fetch Active Session
        SessionResDto session = sessionService.createOrUpdateSession(
                SessionReqDto.builder()
                        .machineId(request.getMachineId())
                        .build()
        );

        log.info("Session Id : {}", session.getSessionId());

        // Step 3 : Hardcoded YOLO Result (Demo)
        String bottleType = "500ml";

        // Step 4 : Calculate Points
        int points = rewardService.calculatePoints(bottleType);

        log.info("Bottle Type : {}", bottleType);
        log.info("Points : {}", points);

        // Step 5 : Add Points To Session
        sessionService.addPoints(session.getSessionId(), points);

        log.info("Points Added To Session");

        // ===================================================
        // DEMO ONLY
        // Simulate Session Timeout
        // ===================================================

        SessionResDto completedSession =
                sessionService.closeSession(request.getMachineId());

        RewardResDto reward =
                rewardService.generateReward(
                        RewardReqDto.builder()
                                .sessionId(completedSession.getSessionId())
                                .build()
                );

        log.info("Reward Generated : {}", reward.getRewardId());

        // Transaction Service (Next)
        log.info("Transaction Service - Pending");

        // MQTT Publish (Next)
        log.info("MQTT Publish - Pending");

        log.info("==========================================");

        return MiddlewareResponse.builder()
                .rewardId(reward.getRewardId())
                .build();
    }
}