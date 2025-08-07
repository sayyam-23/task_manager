package ca.ubc.cpsc210.bank.model;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import org.json.JSONArray;

// Represents a list of tasks 

public class TaskList {
    private List<Task> tasks;

    // EFFECTS: constructs an empty task list
    public TaskList() {
        tasks = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds a task to the list
    public void addTask(Task t) {
        tasks.add(t);
        EventLog.getInstance().logEvent(new Event("Added task: " + t.getDescription()));
    }

    // MODIFIES: this
    // EFFECTS: removes the task at the given index, if valid
    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            Task removed = tasks.get(index);
            tasks.remove(index);
            EventLog.getInstance().logEvent(new Event("Removed task: " + removed.getDescription()));
        }
    }

    // MODIFIES: this
    // EFFECTS: marks task at index complete, if valid
    public void markTaskComplete(int index) {
        if (index >= 0 && index < tasks.size()) {
            Task t = tasks.get(index);
            t.markComplete();
            EventLog.getInstance().logEvent(new Event("Marked complete: " + t.getDescription()));
        }
    }

    // EFFECTS: returns the list of tasks
    public List<Task> getTasks() {
        return tasks;
    }

    // EFFECTS: returns the number of completed tasks
    public int countCompleted() {
        int count = 0;
        for (Task t : tasks) {
            if (t.isCompleted())
                count++;
        }
        return count;
    }

    // EFFECTS: returns the number of incomplete tasks
    public int countIncomplete() {
        return tasks.size() - countCompleted();
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        for (Task t : tasks) {
            jsonArray.put(t.toJson());
        }

        json.put("tasks", jsonArray);
        return json;
    }

    // EFFECTS: parses a TaskList from the given JSON object
    public static TaskList fromJson(JSONObject json) {
        TaskList taskList = new TaskList();
        JSONArray taskArray = json.getJSONArray("tasks");

        for (Object obj : taskArray) {
            JSONObject taskJson = (JSONObject) obj;
            Task task = Task.fromJson(taskJson);
            taskList.addTask(task);
        }

        return taskList;
    }

}
