package org.example.samrky.RewardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.samrky.SessionService.SessionEntity;
import org.example.samrky.SessionService.SessionRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class RewardService implements RewardServiceImpl {

    private final RewardRepo rewardRepo;
    private final SessionRepo sessionRepo;

    @Override
    public RewardResDto generateReward(RewardReqDto request) {

        log.info("=======================================");
        log.info("REWARD SERVICE");
        log.info("Session Id : {}", request.getSessionId());

        // Check if reward already exists
        RewardEntity existingReward = rewardRepo.findBySessionId(request.getSessionId())
                .orElse(null);

        if (existingReward != null) {

            log.info("Reward Already Exists");
            log.info("Reward Id : {}", existingReward.getRewardId());

            return RewardResDto.builder()
                    .rewardId(existingReward.getRewardId())
                    .build();
        }

        // Fetch completed session
        SessionEntity session = sessionRepo.findBySessionId(request.getSessionId())
                .orElseThrow(() ->
                        new RuntimeException("Session Not Found"));

        // Create Reward
        RewardEntity reward = RewardEntity.builder()
                .rewardId(generateRewardId())
                .sessionId(session.getSessionId())
                .totalPoints(session.getTotalPoints())
                .claimed(false)
                .createdAt(LocalDateTime.now())
                .build();

        reward = rewardRepo.save(reward);

        log.info("Reward Generated : {}", reward.getRewardId());
        log.info("Total Points : {}", reward.getTotalPoints());
        log.info("=======================================");

        return RewardResDto.builder()
                .rewardId(reward.getRewardId())
                .build();
    }

    @Override
    public Integer calculatePoints(String bottleType) {

        return switch (bottleType.toLowerCase()) {
            case "250ml" -> 10;
            case "500ml" -> 20;
            case "1l" -> 30;
            default -> 0;
        };
    }

    private String generateRewardId() {

        return "RWD-"
                + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }
}