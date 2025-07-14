package ca.ubc.cpsc210.bank.model;

// Represents an account having an id, owner name and balance (in dollars)
public class Task {
    private String description;
    private boolean completed;

    // REQUIRES: description is not empty
    // MODIFIES: this
    // EFFECTS: constructs a new task with the given description
    public Task(String description) {
        this.description = description;
        this.completed = false;
    }

    // EFFECTS: returns task description
    public String getDescription() {
        return description; 
    }

    // EFFECTS: returns true if task is completed
    public boolean isCompleted() {
        return completed; 
    }

    // MODIFIES: this
    // EFFECTS: marks task as complete
    public void markComplete() {
        this.completed = true;
    }

    // EFFECTS: returns a string representation of the task
    public String toString() {
        return (completed ? "[✓] " : "[ ] ") + description; 
    }
}
   

