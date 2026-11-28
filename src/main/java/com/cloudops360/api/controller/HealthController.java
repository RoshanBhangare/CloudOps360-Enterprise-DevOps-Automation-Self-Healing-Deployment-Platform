
package com.cloudops360.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/v1/health")
    public Map<String, Object> health() {

        return Map.of(
            "application", "CloudOps360",
            "status", "UP",
            "message", "Application is running successfully"
        );
    }
}
