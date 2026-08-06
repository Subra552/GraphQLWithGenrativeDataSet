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
    public DataPage getGeneratedData(@Argument int page, @Argument int size, @Argument SortInput sort, @Argument String status) {
        Pageable pageable;

        if (sort != null) {
            Sort.Direction direction = sort.getDirection() == SortDirection.ASC ? Sort.Direction.ASC : Sort.Direction.DESC;
            pageable = PageRequest.of(page, size, Sort.by(direction, sort.getField()));
        } else {
            pageable = PageRequest.of(page, size);
        }

        Page<GeneratedDataRecord> resultPage;
        if (status != null && !status.trim().isEmpty()) {
            resultPage = generatedDataRepository.findByStatus(status, pageable);
        } else {
            resultPage = generatedDataRepository.findAll(pageable);
        }
        
        return new DataPage(resultPage);
    }

    @QueryMapping
    public Optional<GeneratedDataRecord> getRecordById(@Argument Long id) {
        return generatedDataRepository.findById(id);
    }
}
