import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner input = new Scanner(System.in);
        int choice = 0;

        System.out.println("===== To-Do List Manager =====");

        while (choice != 5) {
            System.out.println();
            System.out.println("1. Add Task");
            System.out.println("2. Show All Tasks");
            System.out.println("3. Mark Task Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter task title: ");
                String title = input.nextLine();
                manager.addTask(title);
            } else if (choice == 2) {
                manager.showTasks();
            } else if (choice == 3) {
                System.out.print("Enter task id: ");
                int id = input.nextInt();
                manager.markTaskDone(id);
            } else if (choice == 4) {
                System.out.print("Enter task id: ");
                int id = input.nextInt();
                manager.deleteTask(id);
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();
    }
}
