public class Task {
    private int id;
    private String title;
    private boolean done;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.done = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        this.done = true;
    }

    public String toFileString() {
        return id + ";" + title + ";" + done;
    }

    public static Task fromFileString(String line) {
        String[] parts = line.split(";");
        Task task = new Task(Integer.parseInt(parts[0]), parts[1]);
        if (parts[2].equals("true")) {
            task.markDone();
        }
        return task;
    }

    public String toString() {
        String status = done ? "[Done]" : "[Pending]";
        return id + ". " + status + " " + title;
    }
}
