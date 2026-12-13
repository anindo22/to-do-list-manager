package com.nova.todo.model;

import java.time.LocalDate;

/**
 * One task in the to-do list.
 * This class only holds data - it matches one row of the "tasks" table.
 */
public class Task {

    private long id;
    private long userId;        // which user owns this task
    private String title;
    private String priority;    // Low, Medium or High
    private LocalDate dueDate;  // may be null if no date was given
    private boolean done;

    public Task() {
    }

    public Task(long id, long userId, String title, String priority,
                LocalDate dueDate, boolean done) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.done = done;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
