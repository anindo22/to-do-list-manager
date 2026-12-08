import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    private ArrayList<Task> tasks;
    private int nextId;
    private final String fileName = "tasks.txt";

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
        loadFromFile();
    }

    public void addTask(String title) {
        Task task = new Task(nextId, title);
        tasks.add(task);
        nextId++;
        saveToFile();
        System.out.println("Task added: " + task);
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        System.out.println("----- Your Tasks -----");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void markTaskDone(int id) {
        Task task = findTask(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        task.markDone();
        saveToFile();
        System.out.println("Marked done: " + task);
    }

    public void deleteTask(int id) {
        Task task = findTask(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        tasks.remove(task);
        saveToFile();
        System.out.println("Deleted: " + task);
    }

    private Task findTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    private void saveToFile() {
        try {
            FileWriter writer = new FileWriter(fileName);
            for (Task task : tasks) {
                writer.write(task.toFileString() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save tasks.");
        }
    }

    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (!line.trim().isEmpty()) {
                    Task task = Task.fromFileString(line);
                    tasks.add(task);
                    if (task.getId() >= nextId) {
                        nextId = task.getId() + 1;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Could not load tasks.");
        }
    }
}
