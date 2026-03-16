package com.example.rateLimiting;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;

@Data
@ConfigurationProperties(prefix = "ratelimiting")
public class RatelimitingProperties extends HashMap<String, RatelimitingProperties.WebhookConfig> {

    @Data
    public static class WebhookConfig {
        private Integer limit;
        private boolean enabled;
    }
}