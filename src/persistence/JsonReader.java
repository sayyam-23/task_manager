package persistence;

import ca.ubc.cpsc210.bank.model.TaskList;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {
    private final String source;

    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads TaskList from file and returns it
    public TaskList read() throws IOException {
        try {
            String content = new String(Files.readAllBytes(Paths.get(source)));
            JSONObject json = new JSONObject(content);
            return TaskList.fromJson(json);
        } catch (IOException e) {
            throw new IOException("Cannot read file: " + source, e);
        }
    }
}
