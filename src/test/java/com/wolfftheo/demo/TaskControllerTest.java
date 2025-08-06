package com.wolfftheo.demo;

import static org.mockito.BDDMockito.given;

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

        given(taskService.getAllTasks(null, "default")).willReturn(new TaskDTO(allTasks));
        
        ResultActions response = mockMvc.perform(get("/api/tasks"));

        System.out.println("Response: " + response.andReturn().getResponse().getContentAsString());

        response.andExpect(status().isOk())
            .andExpect(jsonPath("$.tasks", is(1)));
    }
    
}
