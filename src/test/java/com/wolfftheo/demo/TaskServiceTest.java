package com.wolfftheo.demo;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import com.wolfftheo.demo.Task.Task;
import com.wolfftheo.demo.Task.TaskDTO;
import com.wolfftheo.demo.Task.TaskRepository;
import com.wolfftheo.demo.Task.TaskService;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private TaskDTO taskDTO;

    @BeforeEach
    void setUp() {
        Task task1 = new Task(1, "Title 1", false);
        Task task2 = new Task(2, "Title 2", true);
        taskDTO = new TaskDTO(new ArrayList<>(List.of(task1, task2)));
    }

    @Test
    @DisplayName("Test getAllTasks method with no filters")
    void testGetAllTasksNoFilters() {
        given(taskRepository.findAll()).willReturn(taskDTO.getTasks());

        TaskDTO response = taskService.getAllTasks(null, "default");

        assertEquals(taskDTO.getTasks().size(), response.getTasks().size());
        assertEquals(taskDTO.getTasks().get(0).getTitle(), response.getTasks().get(0).getTitle());
        assertEquals(taskDTO.getTasks().get(1).getTitle(), response.getTasks().get(1).getTitle());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Test getAllTasks method with isDone filter")
    void testGetAllTasksWithIsDoneFilter() {
        
        given(taskRepository.findAll()).willReturn(taskDTO.getTasks());

        TaskDTO response = taskService.getAllTasks(true, "default");

        assertEquals(1, response.getTasks().size());
        assertEquals("Title 2", response.getTasks().get(0).getTitle());
        verify(taskRepository, times(1)).findAll();
    }


    @Test
    @DisplayName("Test getAllTasks method with isDsc sorting")
    void testGetAllTasksWithIsDscSorting() {
        given(taskRepository.findAll()).willReturn(taskDTO.getTasks());

        TaskDTO response = taskService.getAllTasks(null, "isDsc");

        assertEquals(2, response.getTasks().size());
        assertEquals("Title 2", response.getTasks().get(0).getTitle());
        assertEquals("Title 1", response.getTasks().get(1).getTitle());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Test createTask method with valid task")
    void testCreateTask() {
        Task newTask = new Task(2, "Title 2", false);
        given(taskRepository.save(newTask)).willReturn(newTask);
        
        Task response = taskService.createTask(newTask);

        assertEquals(newTask.getId(), response.getId());
        assertEquals(newTask.getTitle(), response.getTitle());
        assertEquals(newTask.isDone(), response.isDone());

        verify(taskRepository, times(1)).save(newTask);

    }

    @Test
    @DisplayName("Test deleteTask method with valid task ID")
    void testDeleteTask() {
        int taskId = 1;
        willDoNothing().given(taskRepository).deleteById(taskId);

        taskService.deleteTask(taskId);

        verify(taskRepository, times(1)).deleteById(taskId);
    }
}