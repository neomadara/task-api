package com.zero.task_api.services;

import com.zero.task_api.models.TaskModel;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    TaskModel createTask(TaskModel task);
    List<TaskModel> getAllTasks();
    Optional<TaskModel> getTaskById(Long id);
    List<TaskModel> getCompledTasks(Boolean completed);

    List<TaskModel> getCompletedTasks();

    TaskModel markTaskAsCompleted(Long id);
    void deleteTask(Long id);
}
