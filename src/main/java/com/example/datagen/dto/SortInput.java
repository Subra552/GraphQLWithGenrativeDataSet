package com.example.datagen.dto;

public class SortInput {
    private String field;
    private SortDirection direction;

    public SortInput() {
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public SortDirection getDirection() {
        return direction;
    }

    public void setDirection(SortDirection direction) {
        this.direction = direction;
    }
}
