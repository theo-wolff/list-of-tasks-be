package com.wolfftheo.demo.Task;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class TaskRepository {
    
    List<Task> tasks;

    TaskRepository(){
        tasks = new ArrayList<>();
        tasks.add(new Task(0, "Task 1" ,false));
    }
}
