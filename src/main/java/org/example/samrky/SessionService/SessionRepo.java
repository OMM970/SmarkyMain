package org.example.samrky.SessionService;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SessionRepo extends JpaRepository<SessionEntity, Long> {

    Optional<SessionEntity> findByMachineIdAndStatus(
            String machineId,
            SessionStatus status
    );

    Optional<SessionEntity> findBySessionId(String sessionId);
}
