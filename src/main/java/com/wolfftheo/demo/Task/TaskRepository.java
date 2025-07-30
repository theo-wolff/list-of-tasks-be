package com.wolfftheo.demo.Task;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.wolfftheo.demo.Exceptions.TaskAlreadyFoundException;
import com.wolfftheo.demo.Exceptions.TaskNotFoundException;

@Component
public class TaskRepository {
    
    private List<Task> tasks;

    TaskRepository(){
        tasks = new ArrayList<>();
        tasks.add(new Task(0, "Task 1" ,false));
        tasks.add(new Task(3, "Task 4" ,true));
        tasks.add(new Task(2, "Task 3" ,false));
        tasks.add(new Task(1, "Task 2" ,true));
    }

    List<Task> findAll(){
        return tasks;
    }

    Task save(Task task) throws TaskAlreadyFoundException {
        if(tasks.stream().anyMatch(t -> t.getTitle().equals(task.getTitle()))){
            throw new TaskAlreadyFoundException("Task with title " + task.getTitle() + " already exists.");
        }
        task.setId(maxId() + 1);
        this.tasks.add(task);
        return task;
    }

    void deleteById(int taskId)  throws TaskNotFoundException {
        if(!tasks.stream().anyMatch(task -> task.getId() == taskId)){
            throw new TaskNotFoundException("Task with ID " + taskId + " not found.");
        }
        tasks.removeIf(task -> task.getId() == taskId);
    }

    private int maxId(){
        return tasks.stream()
            .map(Task::getId)
            .reduce(Integer::max)
            .orElse(0);
    }
}
