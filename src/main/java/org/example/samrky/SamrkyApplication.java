package org.example.samrky;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@ConfigurationPropertiesScan
public class SamrkyApplication {

    public static void main(String[] args) {
        SpringApplication.run(SamrkyApplication.class, args);
    }

}
