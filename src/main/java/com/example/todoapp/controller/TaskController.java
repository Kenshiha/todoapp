package com.example.todoapp.controller;

import com.example.todoapp.entity.Task;
import com.example.todoapp.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks(
            @RequestHeader("X-User-Id") String ownerId){
        return taskService.getAllTask(ownerId);
    }
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id, @RequestHeader("X-User-Id") String ownerId){
        return taskService.getTaskById(id, ownerId)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,"Task Not Found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@Valid @RequestBody Task task, @RequestHeader("X-User-Id") String ownerId){
        task.setId(null);
        return taskService.createTask(task, ownerId);
    }

    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task updateTask,
            @RequestHeader("X-User-Id") String ownerId){
        Task existingTask = taskService.getTaskById(id, ownerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Task Not Found"));

        existingTask.setTitle(updateTask.getTitle());
        existingTask.setDescription(updateTask.getDescription());
        existingTask.setCompleted(updateTask.isCompleted());

        return taskService.createTask(existingTask, ownerId);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id, @RequestHeader("X-User-Id") String ownerId){
        if(taskService.getTaskById(id, ownerId).isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task Not Found");
        }
        taskService.deleteTask(id, ownerId);
    }

}
