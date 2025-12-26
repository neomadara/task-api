package com.zero.task_api.services;

import com.zero.task_api.models.TaskModel;
import com.zero.task_api.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    private static final Logger logger = LoggerFactory.getLogger(TaskServiceImpl.class);
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public TaskModel createTask(TaskModel task) {
        logger.info("Creating new task with title: {}", task.getTitle());
        TaskModel saved = taskRepository.save(task);
        logger.info("Task created with ID: {}", saved.getId());
        return saved;
    }

    @Override
    public List<TaskModel> getAllTasks() {
        logger.info("Fetching all tasks");
        List<TaskModel> tasks = taskRepository.findAll();
        logger.info("Total tasks found: {}", tasks.size());
        return tasks;
    }

    @Override
    public Optional<TaskModel> getTaskById(Long id) {
        logger.info("Fetching task with ID: {}", id);
        Optional<TaskModel> task = taskRepository.findById(id);
        if (task.isEmpty()) {
            logger.warn("Task not found with ID: {}", id);
        } else {
            logger.info("Task found with ID: {}", id);
        }
        return task;
    }

    @Override
    public List<TaskModel> getCompledTasks(Boolean completed) {
        return List.of();
    }

    @Override
    public List<TaskModel> getCompletedTasks() {
        logger.info("Fetching completed tasks");
        List<TaskModel> tasks = taskRepository.findByCompleted(true);
        logger.info("Total completed tasks found: {}", tasks.size());
        return tasks;
    }

    @Override
    public TaskModel markTaskAsCompleted(Long id) {
        logger.info("Marking task as completed with ID: {}", id);
        Optional<TaskModel> optionalTask = taskRepository.findById(id);
        if (optionalTask.isEmpty()) {
            throw new RuntimeException("Task not found with ID: " + id); // O usa una excepción personalizada
        }
        TaskModel task = optionalTask.get();
        task.setCompleted(true);
        TaskModel updatedTask = taskRepository.save(task);
        logger.info("Task marked as completed with ID: {}", id);
        return updatedTask;
    }

    @Override
    public void deleteTask(Long id) {
        logger.info("Deleting task with ID: {}", id);
        if (!taskRepository.existsById(id)) {
            logger.warn("Task not found with ID: {}", id);
            throw new RuntimeException("Task not found with ID: " + id);
        }
        taskRepository.deleteById(id);
        logger.info("Task deleted with ID: {}", id);
    }
}
