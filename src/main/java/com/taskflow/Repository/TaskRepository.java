package com.taskflow.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskflow.Entity.Status;
import com.taskflow.Entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCreatedByEmailOrAssignedToEmail(
            String createdBy, String assignedTo);

    List<Task> findByCreatedByEmailOrAssignedToEmailAndStatus(
            String createdBy, String assignedTo, Status status);
}
