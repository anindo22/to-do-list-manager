package com.nova.todo.controller;

import com.nova.todo.service.TaskService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * The task list page: show tasks, add a task,
 * mark a task done / not done, and delete a task.
 */
@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Show my tasks. The search box sends ?search=word
    @GetMapping("/tasks")
    public String tasks(@RequestParam(required = false) String search,
                        HttpSession session,
                        Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("search", search == null ? "" : search);
        model.addAttribute("tasks", taskService.getTasks(userId, search));
        return "tasks";
    }

    // Add a new task from the form at the top of the page.
    @PostMapping("/tasks/add")
    public String addTask(@RequestParam String title,
                          @RequestParam String priority,
                          @RequestParam(required = false) String dueDate,
                          HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        if (!title.isBlank()) {
            taskService.addTask(userId, title, priority, dueDate);
        }
        return "redirect:/tasks";
    }

    // The checkbox form sends done=true or done=false.
    @PostMapping("/tasks/{id}/done")
    public String setDone(@PathVariable long id,
                          @RequestParam boolean done,
                          HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        taskService.setDone(id, userId, done);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable long id, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        taskService.deleteTask(id, userId);
        return "redirect:/tasks";
    }
}
