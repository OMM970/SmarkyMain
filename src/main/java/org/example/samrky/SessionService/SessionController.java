package org.example.samrky.SessionService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/session")
public class SessionController {
    private final SessionService sessionService;

    @PostMapping("/create")
    public SessionResDto createSession(@RequestBody SessionReqDto request) {
        return sessionService.createOrUpdateSession(request);
    }
    @PostMapping("/close")
    public SessionResDto closeSession(@RequestBody SessionReqDto request) {
        return sessionService.closeSession(request.getMachineId());
    }
}
