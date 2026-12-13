package com.nova.todo.repository;

import com.nova.todo.model.Task;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

/**
 * All SQL for the "tasks" table is written here by hand.
 * Every query also checks user_id, so a user can only see
 * and change his or her own tasks.
 */
@Repository
public class TaskRepository {

    private final JdbcTemplate jdbc;

    public TaskRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Add a new task:  INSERT INTO tasks ...
    public void save(Task task) {
        String sql = "INSERT INTO tasks (user_id, title, priority, due_date, done) "
                + "VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql,
                task.getUserId(),
                task.getTitle(),
                task.getPriority(),
                task.getDueDate() == null ? null : Date.valueOf(task.getDueDate()),
                task.isDone());
    }

    // All tasks of one user. If a search word is given, only matching
    // titles are returned. Unfinished tasks come first.
    public List<Task> findByUser(long userId, String search) {
        String sql = "SELECT id, user_id, title, priority, due_date, done FROM tasks "
                + "WHERE user_id = ? AND LOWER(title) LIKE ? "
                + "ORDER BY done ASC, id DESC";
        String pattern = "%" + search.toLowerCase() + "%";
        return jdbc.query(sql, (rs, rowNum) -> {
            Date date = rs.getDate("due_date");
            return new Task(
                    rs.getLong("id"),
                    rs.getLong("user_id"),
                    rs.getString("title"),
                    rs.getString("priority"),
                    date == null ? null : date.toLocalDate(),
                    rs.getBoolean("done"));
        }, userId, pattern);
    }

    // Mark a task done / not done:  UPDATE tasks SET done = ...
    public void setDone(long taskId, long userId, boolean done) {
        String sql = "UPDATE tasks SET done = ? WHERE id = ? AND user_id = ?";
        jdbc.update(sql, done, taskId, userId);
    }

    // Delete a task:  DELETE FROM tasks WHERE ...
    public void delete(long taskId, long userId) {
        String sql = "DELETE FROM tasks WHERE id = ? AND user_id = ?";
        jdbc.update(sql, taskId, userId);
    }
}
