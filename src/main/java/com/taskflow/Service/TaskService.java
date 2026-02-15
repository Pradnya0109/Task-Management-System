package com.taskflow.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taskflow.Dto.TaskRequest;
import com.taskflow.Entity.Status;
import com.taskflow.Entity.Task;
import com.taskflow.Entity.User;
import com.taskflow.Repository.TaskRepository;
import com.taskflow.Repository.UserRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    public Task createTask(TaskRequest request, String email) {

        User creator = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User assignedUser = userRepository.findByEmail(request.getAssignedTo())
                .orElseThrow(() -> new RuntimeException("Assigned user not found"));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        task.setCreatedBy(creator);
        task.setAssignedTo(assignedUser);

        return taskRepository.save(task);
    }

    public List<Task> getAllTasks(String email, String status) {

        if (status != null) {
            Status taskStatus = Status.valueOf(status.toUpperCase());
            return taskRepository
                    .findByCreatedByEmailOrAssignedToEmailAndStatus(
                            email, email, taskStatus);
        }

        return taskRepository
                .findByCreatedByEmailOrAssignedToEmail(email, email);
    }

    public Task getTaskById(Long id, String email) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getCreatedBy().getEmail().equals(email) &&
            !task.getAssignedTo().getEmail().equals(email)) {
            throw new RuntimeException("Unauthorized access");
        }

        return task;
    }

    public Task updateTask(Long id, TaskRequest request, String email) {

        Task task = getTaskById(id, email);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        return taskRepository.save(task);
    }

    public void deleteTask(Long id, String email) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getCreatedBy().getEmail().equals(email)) {
            throw new RuntimeException("Only creator can delete task");
        }

        taskRepository.delete(task);
    }

    public Task updateStatus(Long id, String status, String email) {

        Task task = getTaskById(id, email);

        Status newStatus = Status.valueOf(status.toUpperCase());
        task.setStatus(newStatus);

        return taskRepository.save(task);
    }
}
