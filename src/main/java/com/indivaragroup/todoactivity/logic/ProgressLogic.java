package com.indivaragroup.todoactivity.logic;

import com.indivaragroup.todoactivity.dto.SubTaskDto;
import com.indivaragroup.todoactivity.dto.TaskDto;
import java.util.ArrayList;

public class ProgressLogic {

    // 4.1 Progress Berdasarkan Status
    public double hitungProgressStatus(TaskDto task) {
        return task.getStatus().getProgressPercentage();
    }

    // 4.2 Progress Berdasarkan Subtask: Jumlah Subtask Done / Total Subtask x 100
    public double hitungProgressSubtask(TaskDto task) {
        ArrayList<SubTaskDto> subtasks = task.getSubtasks();
        if (subtasks.isEmpty()) return 0;

        int doneCount = 0;
        for (SubTaskDto sub : subtasks) {
            if (sub.isDone()) {
                doneCount++;
            }
        }
        return ((double) doneCount / subtasks.size()) * 100;
    }

    // 4.3 Progress Project Berdasarkan Bobot Task
    public double hitungProgressProject(ArrayList<TaskDto> semuaTask) {
        double totalBobotSelesai = 0;
        double totalBobotSemua = 0;

        for (TaskDto task : semuaTask) {
            totalBobotSemua += task.getWeight();
            double persentaseStatus = task.getStatus().getProgressPercentage() / 100.0;
            totalBobotSelesai += (task.getWeight() * persentaseStatus);
        }

        if (totalBobotSemua == 0) return 0;
        return (totalBobotSelesai / totalBobotSemua) * 100;
    }
}