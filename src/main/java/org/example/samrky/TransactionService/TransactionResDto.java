package org.example.samrky.TransactionService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionResDto {
    private Long transactionId;

    private String barcode;

    private String yoloPrediction;

    private String verificationStatus;

    private Integer rewardPoints;

    private LocalDateTime transactionTime;

    private String status;

    private String rewardId;
}
