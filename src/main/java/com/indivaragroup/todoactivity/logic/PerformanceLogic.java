package com.indivaragroup.todoactivity.logic;

import com.indivaragroup.todoactivity.dto.TaskDto;

public class PerformanceLogic {

    // 4.5 Variance Estimasi vs Aktual:
    public double hitungVariance(TaskDto task) {
        return task.getActualHour() - task.getEstimatedHour();
    }

    // 4.6 Produktivitas Task:
    public double hitungProduktivitas(TaskDto task) {
        if (task.getActualHour() == 0) {
            return 0;
        }
        return (task.getEstimatedHour() / task.getActualHour()) * 100;
    }
}