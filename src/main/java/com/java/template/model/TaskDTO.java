package com.java.template.model;

import com.fasterxml.jackson.databind.JsonNode;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class TaskDTO {

    Task task;

    public TaskDTO(JsonNode json) {
        this.task = new Task();
        this.task.setName(json.get("name").toString());
        this.task.setComment(json.get("comment").toString());
        String dateStr = json.get("scheduledDate").toString().replace("\"","");
        this.task.setScheduledDate(parseDateFromString(dateStr));
    }

    public TaskDTO(Task task) {
        this.task = task;
    }

    public TaskDTO(String name, String comment, Date scheduledDate) {
        this.task = new Task();
        this.task.setName(name);
        this.task.setComment(comment);
        this.task.setScheduledDate(scheduledDate);
    }

    public Task getTask() {
        return this.task;
    }

    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        StringBuilder builder = new StringBuilder();
        builder.append("id: ").append(this.task.getId()).append("\n");
        builder.append("name: ").append(this.task.getName()).append("\n");
        builder.append("Comment: ").append((this.task.getComment())).append("\n");
        builder.append("Date: ").append(sdf.format(this.task.getScheduledDate())).append("\n");
        return builder.toString();
    }

    protected Date parseDateFromString(String dateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(dateStr, formatter);
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
