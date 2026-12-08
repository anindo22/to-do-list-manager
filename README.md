# To-Do List Manager

A simple console-based to-do list application written in Java. It uses Object
Oriented Programming concepts: encapsulation, classes and objects, ArrayList,
and file handling for data persistence.

## Features

- Add a task
- Show all tasks with Pending / Done status
- Mark a task as done
- Delete a task
- Tasks are saved to `tasks.txt` and loaded again on the next run

## How to run

Compile and run with any JDK (JDK 21 used during development):

```bash
javac *.java
java Main
```

Or run the jar file directly:

```bash
java -jar ToDoListManager.jar
```

No internet connection or external library is needed.

## Menu

```
===== To-Do List Manager =====
1. Add Task
2. Show All Tasks
3. Mark Task Done
4. Delete Task
5. Exit
```

## Project structure

| File | Purpose |
| ---- | ------- |
| `Task.java` | Task data: id, title, done status |
| `TaskManager.java` | Task list operations and file save/load |
| `Main.java` | Menu and user interaction |

Tasks are stored in `tasks.txt` in the format `id;title;done`, for example
`1;Buy milk;false`.

## Team

- Anindo Paul (252-15-935) — Team Captain
- Md Ashfaq Shahamat Rahi (252-15-903)
- Kotha Bhowal (252-15-305)
- Mim Mahazabin (252-15-900)

Supervisor: Abdullah Al-Amin, Lecturer, Department of Computer Science and
Engineering, Daffodil International University.
