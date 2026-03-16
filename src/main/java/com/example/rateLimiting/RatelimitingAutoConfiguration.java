package com.example.rateLimiting;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(RatelimitingProperties.class)
public class RatelimitingAutoConfiguration {

    @Bean
    public RatelimitingService ratelimitingService(RatelimitingProperties properties) {
        return new RatelimitingService(properties);
    }
}
