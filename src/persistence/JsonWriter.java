package persistence;

import ca.ubc.cpsc210.bank.model.TaskList;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class JsonWriter {
    private final String destination;

    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // EFFECTS: writes TaskList to file in JSON format
    public void write(TaskList taskList) {
        try {
            File file = new File(destination);
            file.getParentFile().mkdirs();

            try (FileWriter writer = new FileWriter(file)) {
                JSONObject json = taskList.toJson();
                writer.write(json.toString(4));
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to write to: " + destination, e);
        }
    }
}
