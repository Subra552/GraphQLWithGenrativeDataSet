package com.example.datagen.controller;

import com.example.datagen.dto.DataPage;
import com.example.datagen.dto.SortDirection;
import com.example.datagen.dto.SortInput;
import com.example.datagen.entity.GeneratedDataRecord;
import com.example.datagen.repository.GeneratedDataRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;

@Controller
public class DataGraphQLController {

    private final GeneratedDataRepository generatedDataRepository;

    public DataGraphQLController(GeneratedDataRepository generatedDataRepository) {
        this.generatedDataRepository = generatedDataRepository;
    }

    @QueryMapping
    public DataPage getGeneratedData(
            @Argument int page, 
            @Argument int size, 
            @Argument SortInput sort, 
            @Argument Long id,
            @Argument String referenceCode,
            @Argument String status,
            @Argument java.math.BigDecimal amount,
            @Argument String date) {
        Pageable pageable;

        if (sort != null) {
            Sort.Direction direction = sort.getDirection() == SortDirection.ASC ? Sort.Direction.ASC : Sort.Direction.DESC;
            pageable = PageRequest.of(page, size, Sort.by(direction, sort.getField()));
        } else {
            pageable = PageRequest.of(page, size);
        }

        java.time.LocalDateTime startDate = null;
        java.time.LocalDateTime endDate = null;
        if (date != null && !date.trim().isEmpty()) {
            try {
                java.time.LocalDate parsedDate = java.time.LocalDate.parse(date);
                startDate = parsedDate.atStartOfDay();
                endDate = parsedDate.plusDays(1).atStartOfDay();
            } catch (Exception e) {
                // Ignore invalid date strings
            }
        }

        if (status != null && status.trim().isEmpty()) {
            status = null;
        }
        if (referenceCode != null && referenceCode.trim().isEmpty()) {
            referenceCode = null;
        }

        java.math.BigDecimal minAmount = null;
        java.math.BigDecimal maxAmount = null;
        if (amount != null) {
            minAmount = amount;
            int scale = Math.max(0, amount.scale());
            if (scale == 1) scale = 2; // E.g., 3654.5 from GraphQL Float should act like 3654.50
            java.math.BigDecimal step = java.math.BigDecimal.ONE.movePointLeft(scale);
            maxAmount = amount.add(step);
        }

        Page<GeneratedDataRecord> resultPage = generatedDataRepository.findWithFilters(
                id, referenceCode, status, minAmount, maxAmount, startDate, endDate, pageable);
        
        return new DataPage(resultPage);
    }

    @QueryMapping
    public Optional<GeneratedDataRecord> getRecordById(@Argument Long id) {
        return generatedDataRepository.findById(id);
    }
}
