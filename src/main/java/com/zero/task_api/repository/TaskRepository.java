package com.zero.task_api.repository;

import com.zero.task_api.models.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<TaskModel, Long> {
    // save ya viene ocn jpaRepository

    // findAll ya viene con jpaRepository

    List<TaskModel> findByCompleted(Boolean completed);
}
