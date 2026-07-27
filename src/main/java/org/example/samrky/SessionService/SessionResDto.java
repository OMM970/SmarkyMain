package org.example.samrky.SessionService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionResDto {
    private String sessionId;

    private String machineId;

    private Map<String, Integer> bottleQuantity;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private SessionStatus status;

    private Integer totalPoints;

}
