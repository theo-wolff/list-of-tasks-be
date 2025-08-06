package com.wolfftheo.demo.Task;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wolfftheo.demo.Exceptions.TaskAlreadyCreatedException;
import com.wolfftheo.demo.Exceptions.TaskNotFoundException;

@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public ResponseEntity<TaskDTO> getAllTasks(@RequestParam(required = false) Boolean isDone, 
            @RequestParam(required = false) String isDsc) {
        return new ResponseEntity<TaskDTO>(taskService.getAllTasks(isDone, isDsc), HttpStatus.OK);
    }

    @PostMapping("/tasks")
    public ResponseEntity<Task> createTask(@RequestBody Task body) throws TaskAlreadyCreatedException {
        return new ResponseEntity<Task>(taskService.createTask(body), HttpStatus.CREATED);
    }    

    @DeleteMapping("/tasks/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable int taskId) throws TaskNotFoundException {
            taskService.deleteTask(taskId);
            return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);        
    }

    @PutMapping("/tasks/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable int taskId, @RequestBody Task body) 
            throws TaskNotFoundException {
        return new ResponseEntity<Task>(taskService.updateTask(taskId, body), HttpStatus.OK);
    }
}
