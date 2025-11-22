package com.java.template.model;

import java.util.Date;

public class TaskDTO {

    Task task;

    public TaskDTO() {
        this.task = new Task();
    }

    public TaskDTO(Task task) {
        this.task = task;
    }

    public TaskDTO(String id, String name, String comment, Date scheduledDate) {
        this.task = new Task();
        this.task.setId(id);
        this.task.setName(name);
        this.task.setComment(comment);
        this.task.setScheduledDate(scheduledDate);
    }

    public Task getTask() {
        return this.task;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("id: ").append(this.task.getId()).append("\n");
        builder.append("name: ").append(this.task.getName()).append("\n");
        builder.append("Comment: ").append((this.task.getComment())).append("\n");
        builder.append("Date: ").append(this.task.getScheduledDate()).append("\n");
        return builder.toString();
    }
}
