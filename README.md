# Task Manager Application

A Java-based to-do list application that allows users to manage tasks efficiently. The app supports adding, removing, and completing tasks, with persistent storage using JSON files.

## ✨ Features
- Add, remove, and complete tasks
- Track completed vs. incomplete task counts
- Save and load task lists from JSON files
- User prompts on startup (load tasks) and exit (save tasks)

## 🛠️ Technologies
- Java  
- JSON (for persistence)  
- JUnit (for testing)

## 🚀 Example
```java
TaskList tasks = new TaskList();
tasks.addTask("Finish resume");
tasks.addTask("Study for exam");
tasks.markComplete("Finish resume");
tasks.save("tasks.json");
