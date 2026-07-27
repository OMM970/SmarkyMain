package org.example.samrky.RewardService;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "reward_table")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RewardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reward_id", nullable = false, unique = true)
    private String rewardId;

    @Column(name = "session_id", nullable = false, unique = true)
    private String sessionId;

    @Column(name = "total_points", nullable = false)
    private Integer totalPoints;

    @Column(name = "claimed", nullable = false)
    private Boolean claimed;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}
