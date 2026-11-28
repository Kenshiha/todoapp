package com.example.todoapp.service;

import com.example.todoapp.entity.Task;
import com.example.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTask(String ownerId){
        return taskRepository.findByOwnerId(ownerId);
    }

    public Optional<Task> getTaskById(Long id, String ownerId){
        return taskRepository.findByIdAndOwnerId(id, ownerId);
    }
    public Task createTask(Task task, String ownerId){
        task.setOwnerId(ownerId);
        return taskRepository.save(task);
    }
    public void deleteTask(Long id, String ownerId){
        taskRepository.findByIdAndOwnerId(id, ownerId)
                .ifPresent(taskRepository::delete);
    }
}
