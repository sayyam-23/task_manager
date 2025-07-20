package persistence;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.*;
import ca.ubc.cpsc210.bank.model.*;

public class JsonReader {

    private String source;

    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads TaskList from file and returns it
    public TaskList read() throws IOException {
        String jsonData = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseTaskList(jsonObject);
    }

    // EFFECTS: parses TaskList from JSON
    private TaskList parseTaskList(JSONObject jsonObject) {
        TaskList tl = new TaskList();
        JSONArray jsonArray = jsonObject.getJSONArray("tasks");

        for (Object obj : jsonArray) {
            JSONObject taskJson = (JSONObject) obj;
            String desc = taskJson.getString("description");
            boolean completed = taskJson.getBoolean("completed");

            Task task = new Task(desc);
            if (completed) task.markComplete();

            tl.addTask(task);
        }

        return tl;
    }
}
