package com.wolfftheo.demo.Task;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.wolfftheo.demo.Exceptions.ErrorEnum;
import com.wolfftheo.demo.Exceptions.TaskAlreadyCreatedException;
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

    public List<Task> findAll(){
        return tasks;
    }

    public Task save(Task task) throws TaskAlreadyCreatedException {
        if(tasks.stream().anyMatch(t -> t.getTitle().equals(task.getTitle()))){
            throw new TaskAlreadyCreatedException("Task with title " + task.getTitle() + " already exists.");
        }
        task.setId(maxId() + 1);
        this.tasks.add(task);
        return task;
    }

    public void deleteById(int taskId)  throws TaskNotFoundException {
        if(!tasks.stream().anyMatch(task -> task.getId() == taskId)){
            throw new TaskNotFoundException("Task with ID " + taskId + " not found.");
        }
        tasks.removeIf(task -> task.getId() == taskId);
    }

    public Task editTask(int taskId, Task task) throws TaskNotFoundException {
        Task newTask = tasks.stream()
            .filter(t -> t.getId() == taskId)
            .findFirst()
            .orElseThrow(() -> new TaskNotFoundException("Task with ID " + taskId + " not found."));
        newTask.setDone(task.isDone());
        return newTask;
    }

    private int maxId(){
        return tasks.stream()
            .map(Task::getId)
            .reduce(Integer::max)
            .orElse(0);
    }

}
