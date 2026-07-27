package org.example.samrky.SessionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class SessionService {

    private final SessionRepo sessionRepo;

    /**
     * Creates a new session if one doesn't exist.
     * Otherwise returns the active session.
     */
    public SessionResDto createOrUpdateSession(SessionReqDto request) {

        log.info("=======================================");
        log.info("SESSION SERVICE");
        log.info("Machine Id : {}", request.getMachineId());

        SessionEntity session = sessionRepo
                .findByMachineIdAndStatus(
                        request.getMachineId(),
                        SessionStatus.ACTIVE
                )
                .orElseGet(() -> {

                    log.info("No Active Session Found");
                    log.info("Creating New Session");

                    SessionEntity newSession = SessionEntity.builder()
                            .sessionId(generateSessionId())
                            .machineId(request.getMachineId())
                            .startTime(LocalDateTime.now())
                            .totalPoints(0)
                            .status(SessionStatus.ACTIVE)
                            .build();

                    return sessionRepo.save(newSession);
                });

        log.info("Active Session : {}", session.getSessionId());
        log.info("Session Processing Completed");
        log.info("=======================================");

        return mapToResponse(session);
    }

    /**
     * Adds bottle points to the active session.
     */
    public void addPoints(String sessionId, int points) {

        log.info("=======================================");
        log.info("ADDING SESSION POINTS");
        log.info("Session Id : {}", sessionId);
        log.info("Points : {}", points);

        SessionEntity session = sessionRepo.findBySessionId(sessionId)
                .orElseThrow(() ->
                        new RuntimeException("Session Not Found"));

        int currentPoints = session.getTotalPoints() == null
                ? 0
                : session.getTotalPoints();

        session.setTotalPoints(currentPoints + points);

        sessionRepo.save(session);

        log.info("Updated Session Total : {}", session.getTotalPoints());
        log.info("=======================================");
    }

    /**
     * Called when ESP32 sends SESSION_TIMEOUT
     */
    public SessionResDto closeSession(String machineId) {

        log.info("=======================================");
        log.info("CLOSING SESSION");
        log.info("Machine Id : {}", machineId);

        SessionEntity session = sessionRepo
                .findByMachineIdAndStatus(
                        machineId,
                        SessionStatus.ACTIVE
                )
                .orElseThrow(() ->
                        new RuntimeException("No Active Session Found"));

        session.setStatus(SessionStatus.COMPLETED);
        session.setEndTime(LocalDateTime.now());

        sessionRepo.save(session);

        log.info("Session Closed : {}", session.getSessionId());
        log.info("Final Points : {}", session.getTotalPoints());
        log.info("=======================================");

        return mapToResponse(session);
    }

    /**
     * Maps Entity -> Response DTO
     */
    private SessionResDto mapToResponse(SessionEntity session) {

        return SessionResDto.builder()
                .sessionId(session.getSessionId())
                .machineId(session.getMachineId())
                .status(session.getStatus())
                .startTime(session.getStartTime())
                .endTime(session.getEndTime())
                .totalPoints(session.getTotalPoints())
                .build();
    }

    /**
     * Generates Unique Session Id
     */
    private String generateSessionId() {

        return "SES-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();
    }
}