package ca.ubc.cpsc210.bank.model;

import java.util.List;

// Represents a list of tasks 

public class TaskList {

    // EFFECTS: constructs an empty task list
    public TaskList() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: adds a task to the list
    public void addTask(Task t) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: removes the task at the given index, if valid
    public void removeTask(int index) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: marks task at index complete, if valid
    public void markTaskComplete(int index) {
       
    }

    // EFFECTS: returns the list of tasks
    public List<Task> getTasks() {
        return null;
    }

    // EFFECTS: returns the number of completed tasks
    public int countCompleted() {
        return 0; 
    }

    // EFFECTS: returns the number of incomplete tasks
    public int countIncomplete() {
        return 0; 
    }

}
