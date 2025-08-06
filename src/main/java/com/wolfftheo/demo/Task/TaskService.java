package com.wolfftheo.demo.Task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wolfftheo.demo.Exceptions.TaskAlreadyCreatedException;
import com.wolfftheo.demo.Exceptions.TaskNotFoundException;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    /**
     * Retrieves all tasks, optionally filtered by completion status and sorted by title.
     *
     * @param isDone if not null, filters tasks by their completion status (true for done, false for not done);
     *               if null, no filtering is applied.
     * @param isDsc determines the sorting order of the tasks by title:
     *              - if "isDsc", sorts titles in descending order;
     *              - if any other value except "default", sorts titles in ascending order;
     *              - if "default", no sorting is applied.
     * @return a TaskDTO containing the filtered and/or sorted list of tasks.
     */
    public TaskDTO getAllTasks(Boolean isDone, String isDsc) {
        List<Task> tasks = new ArrayList<>();

        if (isDone != null) {
            tasks = taskRepository.findAll().stream()
                .filter(task -> task.isDone() == isDone)
                .collect(Collectors.toList());
        } else {
            tasks = taskRepository.findAll();
        }

        if(isDsc != null && !isDsc.equals("default")){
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

    /**
     * Creates a new task and saves it to the repository.
     *
     * @param task the Task object to be created and saved
     * @return the saved Task object
     * @throws TaskAlreadyCreatedException if a task with the same identifier already exists
     */
    public Task createTask(Task task) throws TaskAlreadyCreatedException {
        return taskRepository.save(task);
    }

    /**
     * Deletes the task with the specified ID.
     *
     * @param taskId the ID of the task to be deleted
     * @throws TaskNotFoundException if no task with the given ID exists
     */
    public void deleteTask(int taskId) throws TaskNotFoundException {
        taskRepository.deleteById(taskId);
    }

    /**
     * Updates an existing task with the specified task ID using the provided task details.
     *
     * @param taskId the ID of the task to update
     * @param task the updated task information
     * @return the updated Task object
     * @throws TaskNotFoundException if a task with the specified ID does not exist
     */
    public Task updateTask(int taskId, Task task) throws TaskNotFoundException {
        return taskRepository.editTask(taskId, task);
    }
}
