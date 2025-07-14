package model;

// reprsents a task with a description and completion status 

public class Task {
    private String description;
    private boolean isCompleted;

    // REQUIRES : description is not empty
    // MODIFIES : this
    // EFFECTS : constructs a new task with given description , marked as
    // incompleted
    public Task(String description) {

    }

    // EFFECTS: returns the task description
    public String getDescription() {
            return null;

    }

    // EFFECTS: returns true if task is completed, false otherwise
    public boolean isCompleted() {
            return false;

    }

    // MODIFIES: this
    // EFFECTS: marks the task as completed
    public void markComplete() {

    }

    // EFFECTS: returns string representation of the task with status icon
    @Override
    public String toString() {
        return (isCompleted ? "[✓] " : "[ ] ") + description;
    }

}
