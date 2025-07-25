package com.wolfftheo.demo.Task;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    List<Task> getAllTasks(){
        return taskRepository.tasks;
    }
}
