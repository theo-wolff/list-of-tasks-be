package com.wolfftheo.demo.Task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wolfftheo.demo.Exceptions.TaskAlreadyFoundException;
import com.wolfftheo.demo.Exceptions.TaskNotFoundException;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    TaskDTO getAllTasks(Boolean isDone, String isDsc) {
        List<Task> tasks = new ArrayList<>();

        if (isDone != null) {
            tasks = taskRepository.findAll().stream()
                .filter(task -> task.isDone() == isDone)
                .collect(Collectors.toList());
        } else {
            tasks = taskRepository.findAll();
        }

        if(!isDsc.equals("default")){
            tasks = tasks.stream()
                .sorted(Comparator.comparing(Task::getTitle, (t1, t2) -> {
                    if(isDsc.equals("isDsc")){
                        return t2.compareTo(t1);
                    } else {
                        return t1.compareTo(t2);
                    }
                }))
            .collect(Collectors.toList());
        }

        return new TaskDTO(tasks);
    }

    Task createTask(Task task) throws TaskAlreadyFoundException {
        return taskRepository.save(task);
    }

    TaskDTO getAllTasksDone(){
        return new TaskDTO(taskRepository.findAll().stream()
            .filter(task -> task.isDone())
            .collect(Collectors.toList()));
    }

    TaskDTO getAllTasksNotDone(){
        return new TaskDTO(taskRepository.findAll().stream()
            .filter(task -> !task.isDone())
            .collect(Collectors.toList()));
    }

    TaskDTO getTasksSortedByTitle(boolean isDsc){
        return new TaskDTO(taskRepository.findAll().stream()
            .sorted(Comparator.comparing(Task::getTitle, 
                (t1, t2) -> {
                    if(isDsc){
                        return t2.compareTo(t1);
                    } else {
                        return t1.compareTo(t2);
                    }
                }))
            .collect(Collectors.toList()));
    }

    void deleteTask(int taskId) throws TaskNotFoundException {
        taskRepository.deleteById(taskId);
    }

}
