package com.indivaragroup.todoactivity.dto;

public class SubTaskDto {
    private String title;
    private boolean isDone;

    public SubTaskDto(String title, boolean isDone) {
        this.title = title;
        this.isDone = isDone;
    }

    public boolean isDone() {
        return isDone;
    }
}