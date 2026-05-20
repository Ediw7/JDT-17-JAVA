package com.indivaragroup.todoactivity.constant;

public enum TaskStatus {
    OPEN(0),
    IN_PROGRESS(50),
    READY_REVIEW(80),
    DONE(100),
    CANCELLED(0);

    private final int progressPercentage;

    TaskStatus(int progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }
}