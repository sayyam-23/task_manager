package ca.ubc.cpsc210.bank.model;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.JsonWriter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {
    private TaskList taskList;
    private static final String TEST_FILE_PATH = "./data/testWriterTaskList.json";

    @BeforeEach
    void setup() {
        taskList = new TaskList();
        Task task = new Task("Write Phase 2 Tests");
        taskList.addTask(task);
    }

    @Test
    void testWriteTaskListToFile() {
        JsonWriter writer = new JsonWriter(TEST_FILE_PATH);
        writer.write(taskList);  // no open/close needed anymore

        File file = new File(TEST_FILE_PATH);
        assertTrue(file.exists(), "File should exist after writing.");
        assertTrue(file.length() > 0, "File should not be empty.");
    }
    @Test
void testWriteTaskListJsonContent() {
    JsonWriter writer = new JsonWriter(TEST_FILE_PATH);
    writer.write(taskList);

    try {
        // Read raw file content
        String content = new String(Files.readAllBytes(Paths.get(TEST_FILE_PATH)));
        JSONObject json = new JSONObject(content);

        assertTrue(json.has("tasks"));
        assertEquals(1, json.getJSONArray("tasks").length());

        JSONObject taskJson = json.getJSONArray("tasks").getJSONObject(0);
        assertEquals("Write Phase 2 Tests", taskJson.getString("description"));
        assertFalse(taskJson.getBoolean("completed"));

    } catch (IOException e) {
        fail("Should not throw IOException reading test file");
    }
}
@Test
void testWriterIOException() {
    JsonWriter writer = new JsonWriter("./data/invalid\0path.json"); // Invalid character

    assertThrows(RuntimeException.class, () -> {
        writer.write(taskList);
    });
}

    
}
