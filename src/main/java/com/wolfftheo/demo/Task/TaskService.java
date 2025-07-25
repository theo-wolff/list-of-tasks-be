package com.wolfftheo.demo.Task;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    Task createTask(Task task){
        return taskRepository.save(task);
    }

    List<Task> getAllTasksDone(){
        return taskRepository.findAll().stream()
            .filter(task -> task.isDone())
            .collect(Collectors.toList());
    }

    List<Task> getAllTasksNotDone(){
        return taskRepository.findAll().stream()
            .filter(task -> !task.isDone())
            .collect(Collectors.toList());
    }

}
