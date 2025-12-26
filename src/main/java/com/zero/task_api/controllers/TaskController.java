package com.zero.task_api.controllers;

import com.zero.task_api.models.TaskModel;
import com.zero.task_api.services.TaskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskModel> createTask(@Valid @RequestBody TaskModel task) {
        TaskModel saved = taskService.createTask(task);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        logger.info("Task created with ID: {}", saved.getId());
        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<TaskModel>> getAllTasks() {
       logger.info("Fetching all tasks");
       List<TaskModel> tasks = taskService.getAllTasks();
       logger.info("Total tasks found: {}", tasks.size());
       return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskModel> getTaskById(@PathVariable Long id) {
        logger.info("Fetching task with ID: {}", id);
        Optional<TaskModel> optionalTask = taskService.getTaskById(id);
        if (optionalTask.isEmpty()) {
            logger.warn("Task not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        logger.info("Task found with ID: {}", id);
        return ResponseEntity.ok(optionalTask.get());
    }

    @GetMapping("/completed")
    public ResponseEntity<List<TaskModel>> getCompletedTasks() {
        logger.info("Fetching completed tasks");
        List<TaskModel> tasks = taskService.getCompletedTasks();
        logger.info("Total completed tasks found: {}", tasks.size());
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<TaskModel> markTaskAsCompleted(@PathVariable Long id) {
        logger.info("mark task as completed with ID: {}", id);
        Optional<TaskModel> optionalTask = taskService.getTaskById(id);
        if (optionalTask.isEmpty()) {
            logger.warn("task not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        TaskModel task = optionalTask.get();
        task.setCompleted(true);
        TaskModel updatedTask = taskService.markTaskAsCompleted(id);
        logger.info("Task marked as completed with ID: {}", id);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        logger.info("Deleting task with ID: {}", id);
        try {
            taskService.deleteTask(id);
            logger.warn("Task not found with ID: {}", id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            logger.info("Task deleted with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}
