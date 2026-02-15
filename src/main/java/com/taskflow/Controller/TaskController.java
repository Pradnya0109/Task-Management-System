package com.taskflow.Controller;

import com.taskflow.Dto.TaskRequest;
import com.taskflow.Entity.Task;
import com.taskflow.Service.TaskService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
//@RequestMapping("/api/tasks")
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // ✅ Create New Task
    @PostMapping
    public ResponseEntity<?> createTask(
            @Valid @RequestBody TaskRequest request,
            Principal principal) {

        String email = principal.getName();
        Task task = taskService.createTask(request, email);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Task created successfully");
        response.put("data", task);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<?> getAllTasks(
            @RequestParam(required = false) String status,
            Principal principal) {

        String email = principal.getName();

        List<Task> tasks = taskService.getAllTasks(email, status);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", tasks);

        return ResponseEntity.ok(response);
    }


    // ✅ Get Single Task
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id, Principal principal) {

        String email = principal.getName();
        Task task = taskService.getTaskById(id, email);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", task);

        return ResponseEntity.ok(response);
    }

    // ✅ Update Task
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request,
            Principal principal) {

        String email = principal.getName();
        Task updatedTask = taskService.updateTask(id, request, email);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Task updated successfully");
        response.put("data", updatedTask);

        return ResponseEntity.ok(response);
    }

    // ✅ Delete Task
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id, Principal principal) {

        String email = principal.getName();
        taskService.deleteTask(id, email);

        return ResponseEntity.ok("Task deleted successfully");
    }
    
 // ✅ Update Only Status
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            Principal principal) {

        String email = principal.getName();
        Task updatedTask = taskService.updateStatus(id, status, email);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Task status updated successfully");
        response.put("data", updatedTask);

        return ResponseEntity.ok(response);
    }

}
