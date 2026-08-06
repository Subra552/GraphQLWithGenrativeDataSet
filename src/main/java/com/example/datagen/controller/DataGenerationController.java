package com.example.datagen.controller;

import com.example.datagen.service.DataGeneratorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Data Generation", description = "Endpoints for generating high-volume batch data")
public class DataGenerationController {

    private final DataGeneratorService dataGeneratorService;

    public DataGenerationController(DataGeneratorService dataGeneratorService) {
        this.dataGeneratorService = dataGeneratorService;
    }

    @PostMapping("/generate")
    @Operation(
        summary = "Generate High-Volume Data", 
        description = "Triggers the batch data generation process for a given number of records in chunks of 1000."
    )
    @ApiResponse(responseCode = "200", description = "Data generation completed successfully")
    public ResponseEntity<DataGeneratorService.ExecutionSummary> generateData(
            @Parameter(description = "Total number of records to generate (default: 10000)")
            @RequestParam(defaultValue = "10000") int count) {
        
        DataGeneratorService.ExecutionSummary summary = dataGeneratorService.generateData(count);
        return ResponseEntity.ok(summary);
    }
}
