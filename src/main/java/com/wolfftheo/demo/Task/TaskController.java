package com.wolfftheo.demo.Task;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(required = false) Boolean isDone) {
        if (isDone == null) {
            return new ResponseEntity<>(taskService.getAllTasks(), HttpStatus.OK);
        } else if (isDone) {
            return new ResponseEntity<>(taskService.getAllTasksDone(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(taskService.getAllTasksNotDone(), HttpStatus.OK);
        }
    }

    @PostMapping("/tasks")
    public ResponseEntity<Task> createTask(@RequestBody Task body){
        return new ResponseEntity<Task>(taskService.createTask(body), HttpStatus.CREATED);
    }

    


    
}
