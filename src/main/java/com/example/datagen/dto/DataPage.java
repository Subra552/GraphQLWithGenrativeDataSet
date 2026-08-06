package com.example.datagen.dto;

import com.example.datagen.entity.GeneratedDataRecord;
import org.springframework.data.domain.Page;

import java.util.List;

public class DataPage {
    private List<GeneratedDataRecord> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;

    public DataPage(Page<GeneratedDataRecord> page) {
        this.content = page.getContent();
        this.pageNumber = page.getNumber();
        this.pageSize = page.getSize();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
    }

    public List<GeneratedDataRecord> getContent() {
        return content;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }
}
