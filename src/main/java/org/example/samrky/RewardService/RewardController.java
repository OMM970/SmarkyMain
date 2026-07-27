package org.example.samrky.RewardService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/reward")
public class RewardController {
    private final RewardServiceImpl rewardService;

    @PostMapping("/generate")
    public RewardResDto generateReward(@RequestBody RewardReqDto request) {
        return rewardService.generateReward(request);
    }


}
