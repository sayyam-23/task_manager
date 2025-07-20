package ca.ubc.cpsc210.bank.model;

import org.json.JSONObject;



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

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("description", description);
        json.put("completed", completed);
        return json;
    }
    // EFFECTS: parses a Task from the given JSON object
    public static Task fromJson(JSONObject json) {
        String description = json.getString("description");
        boolean completed = json.getBoolean("completed");

        Task task = new Task(description);
        if (completed) {
            task.markComplete();
        }
        return task;
    }

    
    
}
   

