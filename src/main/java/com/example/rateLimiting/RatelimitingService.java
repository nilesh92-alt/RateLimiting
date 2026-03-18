package com.example.rateLimiting;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;

@RequiredArgsConstructor
public class RatelimitingService {

    private final RatelimitingProperties properties;

    private static final int DEFAULT_LIMIT = 20;

    @Cacheable(value = "ratelimit", key = "#webhookPath")
    public Integer getLimit(String webhookPath) {

        System.out.println("From the map");
        RatelimitingProperties.WebhookConfig config = properties.get(webhookPath);

        if (config == null) {
            throw new RuntimeException("Webhook not configured: " + webhookPath);
        }

        Integer limit = config.getLimit();

        if (limit == 0) {
            limit = DEFAULT_LIMIT;
        }
        if(limit < 0){
            throw new RuntimeException("Limit should not be in negative for webhoopath :"+ webhookPath);
        }

        return limit;
    }


//    private final RatelimitingProperties properties;
//
//    @Cacheable(value = "ratelimit", key = "#webhookPath")
//    public RatelimitingProperties.WebhookConfig getConfig(String webhookPath) {
//
//        RatelimitingProperties.WebhookConfig config = properties.get(webhookPath);
//
//        if (config == null) {
//            throw new RuntimeException("Webhook not configured: " + webhookPath);
//        }
//
//        return config;
//    }
//
//    public Integer getLimit(String webhookPath) {
//
//        RatelimitingProperties.WebhookConfig config = getConfig(webhookPath);
//
//        if (config.getLimit() == null) {
//            return 20; // default limit
//        }
//
//        return config.getLimit();
//    }
//
//    public Boolean isEnabled(String webhookPath) {
//
//        RatelimitingProperties.WebhookConfig config = getConfig(webhookPath);
//
//        return Boolean.TRUE.equals(config.getEnabled());
//    }
}