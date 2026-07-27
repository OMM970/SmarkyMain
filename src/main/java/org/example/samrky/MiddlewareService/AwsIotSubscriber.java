package org.example.samrky.MiddlewareService;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
@Slf4j
public class AwsIotSubscriber {
    private final AwsIOTProperties properties;
    private final MiddlewareService middlewareService;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void init() {

        log.info("=====================================");
        log.info("AWS IoT Subscriber Starting...");
        log.info("Endpoint : {}", properties.getEndpoint());
        log.info("Client ID: {}", properties.getClientId());
        log.info("Topic    : {}", properties.getTopic());
        log.info("=====================================");

        // Next step:
        // Connect to AWS IoT Core
        // Subscribe to MQTT Topic
    }
}
