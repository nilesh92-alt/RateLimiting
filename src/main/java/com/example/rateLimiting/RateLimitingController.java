package com.example.rateLimiting;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RateLimitingController {

//    private final RatelimitingConfig ratelimitingConfig;

    @GetMapping("/ratelimit")
    public String getRatelimit() {
//        RatelimitingConfig.RatelimitingProperties ratelimitingProperties = ratelimitingConfig.getRatelimitingProperties(webhookPath);
//        System.out.println("Limit for webhookpath " + webhookPath + "  is " + ratelimitingProperties.getLimit());
        return "welcome to ratelimit controller";
    }

}
