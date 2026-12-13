package com.nova.todo.service;

import com.nova.todo.model.Task;
import com.nova.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Task logic: add, list, finish and delete tasks.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getTasks(long userId, String search) {
        if (search == null) {
            search = "";
        }
        return taskRepository.findByUser(userId, search.trim());
    }

    public void addTask(long userId, String title, String priority, String dueDate) {
        LocalDate date = null;
        if (dueDate != null && !dueDate.isBlank()) {
            date = LocalDate.parse(dueDate);   // the date box sends yyyy-MM-dd
        }
        Task task = new Task(0, userId, title.trim(), priority, date, false);
        taskRepository.save(task);
    }

    public void setDone(long taskId, long userId, boolean done) {
        taskRepository.setDone(taskId, userId, done);
    }

    public void deleteTask(long taskId, long userId) {
        taskRepository.delete(taskId, userId);
    }
}
