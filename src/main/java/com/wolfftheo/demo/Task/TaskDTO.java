package com.wolfftheo.demo.Task;

import java.util.List;

public class TaskDTO {
    private List<Task> tasks; //utiliser map ? values mais consignes

    public TaskDTO() {}

    public TaskDTO(List<Task> tasks) {
        this.tasks = tasks;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
}
