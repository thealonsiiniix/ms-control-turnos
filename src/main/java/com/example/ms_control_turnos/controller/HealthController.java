package com.example.ms_control_turnos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Endpoint público para comprobar que el servicio está levantado
 * (lo usa el despliegue y se puede exponer en API Gateway).
 */
@RestController
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "servicio", "ms-control-turnos"));
    }
}
