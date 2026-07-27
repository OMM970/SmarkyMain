package org.example.samrky.TransactionService;

import lombok.RequiredArgsConstructor;
import org.example.samrky.RewardService.RewardService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TrasnsactionRepo trasnsactionRepo;
    private final RewardService rewardService;

    public TransactionResDto createTransaction(TransactionReqDto request) {

        // Calculate reward points
//        Integer points = rewardService.calculatePoints(request.getYoloPrediction());

        // Generate Reward ID
        String rewardId = "RWD-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Create Entity
        TransactionEntity transaction = TransactionEntity.builder()
                .sessionId(request.getSessionId())
                .machineId(request.getMachineId())
                .barcode(request.getBarcode())
                .imagePath(request.getImagePath())
                .yoloPrediction(request.getYoloPrediction())
                .verificationStatus(TransactionEnum.SUCESS)
//                .rewardPoints(points)
                .transactionTime(LocalDateTime.now())
                .status("SUCCESS")
                .build();

        TransactionEntity savedTransaction =
                trasnsactionRepo.save(transaction);

        // Response
        return TransactionResDto.builder()
                .transactionId(savedTransaction.getTransactionId())
                .rewardPoints(savedTransaction.getRewardPoints())
                .verificationStatus(String.valueOf(savedTransaction.getVerificationStatus()))
                .transactionTime(savedTransaction.getTransactionTime())
                .status(savedTransaction.getStatus())
                .barcode(savedTransaction.getBarcode())
                .build();
    }
}
