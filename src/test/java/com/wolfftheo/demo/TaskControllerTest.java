package com.wolfftheo.demo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.List;


import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wolfftheo.demo.Task.Task;
import com.wolfftheo.demo.Task.TaskController;
import com.wolfftheo.demo.Task.TaskDTO;
import com.wolfftheo.demo.Task.TaskService;

import jakarta.inject.Inject;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.CoreMatchers.is;

@WebMvcTest(TaskController.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllTasks() throws Exception {
        List<Task> allTasks = List.of(
            new Task(1, "Task 1", false),
            new Task(2, "Task 2", true)
        );

        given(taskService.getAllTasks(null, null)).willReturn(new TaskDTO(allTasks));
        
        ResultActions response = mockMvc.perform(get("/api/tasks"));

        verify(taskService, times(1)).getAllTasks(null, null);
        response.andExpect(status().isOk())
            .andExpect(jsonPath("$.tasks[0].id", is(1)))
            .andExpect(jsonPath("$.tasks[0].title", is("Task 1")))
            .andExpect(jsonPath("$.tasks[0].done", is(false)))
            .andExpect(jsonPath("$.tasks[1].id", is(2)))
            .andExpect(jsonPath("$.tasks[1].title", is("Task 2")))
            .andExpect(jsonPath("$.tasks[1].done", is(true)));
    }


    @Test
    public void testCreateTask() throws Exception {
        Task newTask = new Task(3, "Task 3", false);
        given(taskService.createTask(any())).willReturn(newTask);

        ResultActions response = mockMvc.perform(post("/api/tasks")
            .contentType("application/json")
            .content(objectMapper.writeValueAsString(newTask)));

        verify(taskService, times(1)).createTask(any());
        response.andExpect(status().isCreated())
            .andExpect(jsonPath("$.id", is(3)))
            .andExpect(jsonPath("$.title", is("Task 3")))
            .andExpect(jsonPath("$.done", is(false)));
    }

    @Test
    public void testDeleteTask() throws Exception {
        int taskId = 1;
        doNothing().when(taskService).deleteTask(taskId);

        ResultActions response = mockMvc.perform(delete("/api/tasks/{taskId}", taskId));

        verify(taskService, times(1)).deleteTask(taskId);
        response.andExpect(status().isNoContent());
    }

    @Test
    public void testUpdateTask() throws Exception {
        int taskId = 1;
        Task updatedTask = new Task(taskId, "Updated Task", true);
        given(taskService.updateTask(anyInt(), any())).willReturn(updatedTask);

        ResultActions response = mockMvc.perform(put("/api/tasks/{taskId}", taskId)
            .contentType("application/json")
            .content(objectMapper.writeValueAsString(updatedTask)));

        verify(taskService, times(1)).updateTask(anyInt(), any());
        response.andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is(taskId)))
            .andExpect(jsonPath("$.title", is("Updated Task")))
            .andExpect(jsonPath("$.done", is(true)));
    }
    
}
