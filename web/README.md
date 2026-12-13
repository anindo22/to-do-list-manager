# To-Do List Manager (Web Version)

A simple task-management web application built with **Java + Spring Boot + SQL**.
It is the web version of our Object Oriented Programming course project at
Daffodil International University.

[![Deploy to Render](https://render.com/images/deploy-to-render-button.svg)](https://render.com/deploy?repo=https://github.com/anindo22/to-do-list-manager)

## Features

- Create account and log in (password is saved as a hash, never as plain text)
- Add a task with priority (Low / Medium / High) and due date
- See all my tasks — unfinished tasks come first
- Mark a task done / not done with one click
- Delete a task
- Search tasks by title
- Every user sees only his or her own tasks

## How it works

```
Browser (HTML page)  ->  Controller (Java)  ->  Service (Java)
                     ->  Repository (hand-written SQL)  ->  Database
```

- The pages are plain HTML with the CSS inside the same file.
  There is no separate CSS or JavaScript file.
- All the real work is done by Java.
- All SQL queries (`INSERT`, `SELECT`, `UPDATE`, `DELETE`) are written
  by hand in the `repository` package.

## Project structure

```
src/main/java/com/nova/todo/
  TodoApplication.java          main class, starts the app
  model/
    User.java                   one user (one row of the users table)
    Task.java                   one task (one row of the tasks table)
  repository/
    UserRepository.java         SQL for users
    TaskRepository.java         SQL for tasks
  service/
    UserService.java            register + login logic
    TaskService.java            task logic
  controller/
    AuthController.java         login / register / logout pages
    TaskController.java         task list page

src/main/resources/
  templates/
    home.html                   home page with features (CSS inside)
    login.html                  login page (CSS inside)
    register.html               create account page (CSS inside)
    tasks.html                  task list page (CSS inside)
  schema.sql                    creates the users and tasks tables
  application.properties        settings for your own computer (H2 database)
  application-prod.properties   settings for the online server (PostgreSQL)
```

## Database

Two tables only, created automatically from `schema.sql`:

```sql
CREATE TABLE users (
    id       BIGINT PRIMARY KEY,
    name     VARCHAR(100),
    username VARCHAR(50) UNIQUE,
    password VARCHAR(200)
);

CREATE TABLE tasks (
    id       BIGINT PRIMARY KEY,
    user_id  BIGINT,
    title    VARCHAR(200),
    priority VARCHAR(10),
    due_date DATE,
    done     BOOLEAN
);
```

## Run on your own computer

You need Java 21 and Maven. Then:

```
mvn spring-boot:run
```

Open http://localhost:8080 in your browser.
On your computer it uses a small H2 SQL database and saves data
in the `./data` folder, so nothing else needs to be installed.

## Publish online (one click, no settings)

1. Click the **Deploy to Render** button at the top of this page.
2. Log in to Render with GitHub and click **Apply**.
3. Wait a few minutes. Render creates the website **and** the
   PostgreSQL database and connects them automatically
   (see `render.yaml`). No password or setting has to be typed.
4. Open the link Render gives you, like
   `https://todo-list-manager.onrender.com`

Note: on the free plan the site sleeps when nobody uses it for a while,
so the first open can take about a minute. Open it once before a
presentation.

## Team

- Anindo Paul (252-15-935) — Team Captain
- Md Ashfaq Shahamat Rahi (252-15-903)
- Kotha Bhowal (252-15-305)
- Mim Mahazabin (252-15-900)

Object Oriented Programming, CSE, Daffodil International University.
