package com.example.taskmanager.controller;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Status;
import com.example.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService) { this.taskService = taskService; }

    @PostMapping
    public Task createTask(@RequestBody Task task) { return taskService.createTask(task); }

    @GetMapping
    public List<Task> getAllTasks() { return taskService.getAllTasks(); }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) { return taskService.getTaskById(id); }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) { return taskService.updateTask(id, task); }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }

    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable Status status) { return taskService.getTasksByStatus(status); }

    @GetMapping("/due/{date}")
    public List<Task> getTasksByDueDate(@PathVariable String date) {
        LocalDate dueDate = LocalDate.parse(date);
        return taskService.getTasksByDueDate(dueDate);
    }
}
