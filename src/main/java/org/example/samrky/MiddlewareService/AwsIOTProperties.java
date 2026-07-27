package org.example.samrky.MiddlewareService;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "spring.aws.iot")
@Data
public class AwsIOTProperties {
    private String endpoint;
    private String clientId;
    private String topic;
    private String certificate;
    private String privateKey;
    private String rootCA;
}
