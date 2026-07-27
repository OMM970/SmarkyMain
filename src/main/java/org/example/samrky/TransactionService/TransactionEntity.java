package org.example.samrky.TransactionService;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transaction_table")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "session_id", nullable = false)
    private String sessionId;

    @Column(name = "machine_id", nullable = false)
    private String machineId;

    @Column(name = "barcode", nullable = false)
    private String barcode;

    @Column(name = "image_path", nullable = false)
    private String imagePath;

    @Column(name = "yolo_prediction", nullable = false)
    private String yoloPrediction;

    @Column(name = "verification_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionEnum verificationStatus;


    @Column(name = "reward_points", nullable = false)
    private Integer rewardPoints;


    @Column(name = "transaction_time", nullable = false)
    private LocalDateTime transactionTime;

    @Column(name = "status", nullable = false)
    private String status;
}

