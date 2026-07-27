package org.example.samrky.RewardService;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RewardRepo extends JpaRepository<RewardEntity,Long> {
    Optional<RewardEntity> findBySessionId(String sessionId);

}
