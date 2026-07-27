package org.example.samrky.RewardService;

import java.util.List;

public interface RewardServiceImpl {
    public RewardResDto generateReward(RewardReqDto request);

    public Integer calculatePoints(String bottleType);

}
