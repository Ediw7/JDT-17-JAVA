package com.indivaragroup.todoactivity.logic;

import com.indivaragroup.todoactivity.constant.TaskStatus;
import com.indivaragroup.todoactivity.dto.TaskDto;
import java.util.ArrayList;

public class WorkloadLogic {

    // 4.4 Workload Assignee:
    // Task aktif = Open, In Progress, Ready Review
    public double hitungWorkload(ArrayList<TaskDto> semuaTask, String assignee) {
        double workload = 0;

        for (TaskDto task : semuaTask) {
            boolean isMilikAssignee = task.getAssignee().equalsIgnoreCase(assignee);
            boolean isTaskAktif = (task.getStatus() == TaskStatus.OPEN ||
                    task.getStatus() == TaskStatus.IN_PROGRESS ||
                    task.getStatus() == TaskStatus.READY_REVIEW);

            if (isMilikAssignee && isTaskAktif) {
                workload += task.getEstimatedHour();
            }
        }
        return workload;
    }
}