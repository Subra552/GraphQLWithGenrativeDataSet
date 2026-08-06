package com.example.datagen.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class DataGeneratorService {

    private final JdbcTemplate jdbcTemplate;

    public DataGeneratorService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public ExecutionSummary generateData(int totalCount) {
        long startTime = System.currentTimeMillis();
        int batchSize = 1000;
        int processedCount = 0;
        
        String sql = "INSERT INTO gen_data_records (reference_code, status, amount, created_at, json_payload) VALUES (?, ?, ?, ?, ?)";
        
        for (int i = 0; i < totalCount; i += batchSize) {
            int currentBatchSize = Math.min(batchSize, totalCount - i);
            List<Object[]> batchArgs = new ArrayList<>();
            
            for (int j = 0; j < currentBatchSize; j++) {
                Object[] args = new Object[5];
                args[0] = "REF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                args[1] = getRandomStatus();
                args[2] = BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(10.0, 10000.0));
                args[3] = LocalDateTime.now().minusDays(ThreadLocalRandom.current().nextInt(0, 30));
                args[4] = generateJsonPayload((String) args[0]);
                batchArgs.add(args);
            }
            
            jdbcTemplate.batchUpdate(sql, batchArgs);
            processedCount += currentBatchSize;
        }

        long executionTimeMs = System.currentTimeMillis() - startTime;
        double throughputPerSec = executionTimeMs > 0 ? (processedCount * 1000.0) / executionTimeMs : processedCount;

        return new ExecutionSummary(processedCount, executionTimeMs, throughputPerSec, "SUCCESS");
    }
    
    private String getRandomStatus() {
        String[] statuses = {"PENDING", "APPROVED", "REJECTED", "PROCESSING", "COMPLETED"};
        return statuses[ThreadLocalRandom.current().nextInt(statuses.length)];
    }
    
    private String generateJsonPayload(String refCode) {
        // Generate a dynamic realistic JSON payload string
        return String.format(
            "{\"metadata\": {\"source\": \"api\", \"timestamp\": \"%s\"}, \"transaction\": {\"id\": \"%s\", \"currency\": \"USD\"}, \"tags\": [\"batch\", \"generated\"]}",
            LocalDateTime.now(), refCode
        );
    }
    
    public record ExecutionSummary(int processedCount, long executionTimeMs, double throughputPerSec, String status) {}
}
