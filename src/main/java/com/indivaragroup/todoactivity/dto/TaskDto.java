package com.indivaragroup.todoactivity.dto;

import com.indivaragroup.todoactivity.constant.TaskStatus;
import java.time.LocalDate; // 1. Perbaikan Import LocalDate
import java.util.ArrayList;

public class TaskDto {
    private String taskId;
    private String project;
    private String title;
    private String description;
    private String assignee;
    private String priority;
    private TaskStatus status;
    private LocalDate startDate;
    private LocalDate dueDate;
    private double estimatedHour;
    private double actualHour;
    private double weight;
    private ArrayList<SubTaskDto> subtasks; 

    // 2. Perbaikan Constructor (Masukkan semua variabel)
    public TaskDto(String taskId, String project, String title, String description,
                   String assignee, String priority, TaskStatus status,
                   LocalDate startDate, LocalDate dueDate, double estimatedHour,
                   double actualHour, double weight) {
        this.taskId = taskId;
        this.project = project;
        this.title = title;
        this.description = description;
        this.assignee = assignee;
        this.priority = priority;
        this.status = status;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.estimatedHour = estimatedHour;
        this.actualHour = actualHour;
        this.weight = weight;
        this.subtasks = new ArrayList<>();
    }

    // 3. Perbaikan Getter (Pintu keluar semua data)
    public String getTaskId() { return taskId; }
    public String getProject() { return project; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAssignee() { return assignee; }
    public String getPriority() { return priority; }
    public TaskStatus getStatus() { return status; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getDueDate() { return dueDate; }
    public double getEstimatedHour() { return estimatedHour; }
    public double getActualHour() { return actualHour; }
    public double getWeight() { return weight; }
    public ArrayList<SubTaskDto> getSubtasks() { return subtasks; }

    // (Opsional) Setter untuk status & actual hour karena biasanya ini sering di-update
    public void setStatus(TaskStatus status) { this.status = status; }
    public void setActualHour(double actualHour) { this.actualHour = actualHour; }

    public void addSubtask(SubTaskDto subtask) {
        this.subtasks.add(subtask);
    }
}