package org.example.project_base_spring_mvc.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.project_base_spring_mvc.custom_validate.ValidDate;
import org.example.project_base_spring_mvc.custom_validate.ValidPriority;

import java.time.LocalDate;

@ValidDate
public class TaskItem {
    @NotBlank(message = "ID không được để trống")
    private String taskId;

    @NotBlank(message = "Tên công việc không được để trống")
    @Min(value = 5, message = "Tên công việc phải có ít nhất 5 ký tự")
    private String title;

    @NotNull(message = "Ngày hết hạn không được để trống")
    private LocalDate deadline;

    @NotBlank(message = "Mức độ ưu tiên không được để trống")
    @ValidPriority
    private String priority;

    public TaskItem(String taskId, String title, LocalDate deadline, String priority) {
        this.taskId = taskId;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
