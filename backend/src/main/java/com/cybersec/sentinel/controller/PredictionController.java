package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.dto.PredictionDTOs.FuturePredictionResponse;
import com.cybersec.sentinel.dto.PredictionDTOs.PredictionSummary;
import com.cybersec.sentinel.service.PredictionEngineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/predictions")
@Tag(name = "Prediction & Forecasting Engine", description = "Future threat sequence forecasting, risk trend analysis, and automated countermeasure recommendations.")
public class PredictionController {

    private final PredictionEngineService predictionEngineService;

    public PredictionController(PredictionEngineService predictionEngineService) {
        this.predictionEngineService = predictionEngineService;
    }

    @GetMapping("/forecast/{threatId}")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Forecast Future Attack Sequence", description = "Forecast follow-up attack vectors based on kill-chain progression.")
    public ResponseEntity<FuturePredictionResponse> forecastFutureAttack(@PathVariable Long threatId) {
        return ResponseEntity.ok(predictionEngineService.forecastFutureAttack(threatId));
    }

    @GetMapping("/summary")
    @PreAuthorize("hasRole('VIEWER') or hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Prediction Engine Summary", description = "Retrieve overall AI classification counts, average confidence metrics, and forecasts.")
    public ResponseEntity<PredictionSummary> getPredictionSummary() {
        return ResponseEntity.ok(predictionEngineService.getPredictionSummary());
    }
}
