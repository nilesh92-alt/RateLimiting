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

    @Bean
    public OracleMemberShipProvider oracleMemberShipProvider() {
        return new OracleMemberShipProvider();
    }

    @Bean
    public FleetSizeProvider fleetSizeProvider(OracleMemberShipProvider provider) {
        return new FleetSizeProviderImpl(provider);
    }

    @Bean
    public PerCustomerRateLimiter perCustomerRateLimiter(FleetSizeProvider fleetSizeProvider, RatelimitingService ratelimitingService) {
        return new PerCustomerRateLimiter(fleetSizeProvider, ratelimitingService);
    }
}
