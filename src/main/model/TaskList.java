package model;

import java.util.List;

//  Represents a collection of tasks.
public class TaskList {

    // MODIFIES: this
    // EFFECTS: creates an empty list of tasks
    public TaskList() {

    }

    // MODIFIES: this
    // EFFECTS: adds the given task to the list 
    public void addTask() {

    }

    // MODIFIES: this
    // EFFECTS: removes the task at the given index if valid; does nothing otherwise
    public void removeTask(int index) {
    }


    // MODIFIES: this
    //  EFFECTS: marks the task at the given index as completed if valid; does nothing otherwise
    public void markTaskComplete(int index) {

    }

    // EFFECTS : returns the list oftasks 
    public List<Task> getTasks() {
        return null;
    }

    // EFFECTS : returns the number of completed tasks
    public int countCompleted() {
        return 0;
    }

        // EFFECTS : returns the number of incomplete tasks
    public int countIncomplete() {
        return 0;
    }
}
