package org.example.samrky.RewardService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RewardReqDto {
    private String sessionId;
    private Integer totalPoints;
    private Integer bottleCount;
    private String bottleType;

}
