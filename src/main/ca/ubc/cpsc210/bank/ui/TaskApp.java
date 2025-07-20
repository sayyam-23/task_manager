package ca.ubc.cpsc210.bank.ui;

import java.io.IOException;
import java.util.Scanner;

import ca.ubc.cpsc210.bank.model.TaskList;
import persistence.JsonReader;
import persistence.JsonWriter;
import ca.ubc.cpsc210.bank.model.Task;

public class TaskApp {
    private TaskList taskList;
    private Scanner input;

    public TaskApp() {
        taskList = new TaskList();
        input = new Scanner(System.in);
    }

    // EFFECTS: runs the task manager app
    public void run() {
        boolean running = true;
        System.out.println("Welcome to Task Manager!");

        while (running) {
            printMenu();
            String cmd = input.nextLine();

            switch (cmd) {
                case "1":
                    addTask();
                    break;
                case "2":
                    viewTasks();
                    break;
                case "3":
                    markTaskComplete();
                    break;
                case "4":
                    removeTask();
                    break;
                case "5":
                    viewStats();
                    break;
                case "6":
                    running = false;
                    break;
                case "7":
                    saveTasks();
                    break;
                case "8":
                    loadTasks();
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println("\nChoose an option:");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark a task as complete");
        System.out.println("4. Remove a task");
        System.out.println("5. View task statistics");
        System.out.println("6. Quit");
        System.out.println("7. Save tasks to file");
        System.out.println("8. Load tasks from file");

    }

    private void addTask() {
        System.out.print("Enter task description: ");
        String description = input.nextLine();
        taskList.addTask(new Task(description));
        System.out.println("Task added.");
    }

    private void viewTasks() {
        int index = 0;
        for (Task t : taskList.getTasks()) {
            System.out.println(index + ": " + t.toString());
            index++;
        }
    }

    private void markTaskComplete() {
        System.out.print("Enter index of task to mark complete: ");
        int index = Integer.parseInt(input.nextLine());
        taskList.markTaskComplete(index);
    }

    private void removeTask() {
        System.out.print("Enter index of task to remove: ");
        int index = Integer.parseInt(input.nextLine());
        taskList.removeTask(index);
    }

    private void viewStats() {
        System.out.println("Completed tasks: " + taskList.countCompleted());
        System.out.println("Incomplete tasks: " + taskList.countIncomplete());
    }

    private void saveTasks() {
        JsonWriter writer = new JsonWriter("./data/tasks.json");
        try {
            writer.write(taskList);  // no open/close needed
            System.out.println("Tasks successfully saved.");
        } catch (RuntimeException e) {
            System.out.println("Failed to save tasks.");
        }
    }
    

    private void loadTasks() {
        JsonReader reader = new JsonReader("./data/tasks.json");
        try {
            taskList = reader.read();
            System.out.println("Tasks successfully loaded.");
        } catch (IOException e) {
            System.out.println("Failed to load tasks.");
        }
    }

}
