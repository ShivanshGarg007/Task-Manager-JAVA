package com.example.taskmanager.service;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Status;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    public TaskServiceImpl(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    @Override
    public Task createTask(Task task) {
        if (task.getStatus() == null) task.setStatus(Status.PENDING);
        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(Long id, Task task) {
        Task existing = taskRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Task not found with id " + id));
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setDueDate(task.getDueDate());
        existing.setStatus(task.getStatus());
        return taskRepository.save(existing);
    }

    @Override
    public void deleteTask(Long id) { taskRepository.deleteById(id); }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Task not found with id " + id));
    }

    @Override
    public List<Task> getAllTasks() { return taskRepository.findAll(); }
    @Override
    public List<Task> getTasksByStatus(Status status) { return taskRepository.findByStatus(status); }
    @Override
    public List<Task> getTasksByDueDate(LocalDate dueDate) { return taskRepository.findByDueDate(dueDate); }
}
