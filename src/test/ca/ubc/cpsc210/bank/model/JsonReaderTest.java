package ca.ubc.cpsc210.bank.model;

import persistence.JsonReader;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/no_such_file.json");
        assertThrows(IOException.class, reader::read);
    }

    @Test
    void testReaderEmptyTaskList() {
        String path = "./data/testReaderEmptyTasks.json";
        String emptyJson = "{ \"tasks\": [] }";

        try {
            Files.write(Paths.get(path), emptyJson.getBytes());

            JsonReader reader = new JsonReader(path);
            TaskList taskList = reader.read();

            assertNotNull(taskList);
            assertEquals(0, taskList.getTasks().size());

        } catch (IOException e) {
            fail("Should not throw IOException");
        }
    }

    @Test
    void testReaderGeneralTaskList() {
        String path = "./data/testReaderGeneralTasks.json";
        String json = "{\n" +
                "  \"tasks\": [\n" +
                "    {\n" +
                "      \"description\": \"Do Lab\",\n" +
                "      \"completed\": true\n" +
                "    },\n" +
                "    {\n" +
                "      \"description\": \"Buy groceries\",\n" +
                "      \"completed\": false\n" +
                "    }\n" +
                "  ]\n" +
                "}";

        try {
            Files.write(Paths.get(path), json.getBytes());

            JsonReader reader = new JsonReader(path);
            TaskList taskList = reader.read();

            assertEquals(2, taskList.getTasks().size());

            Task t1 = taskList.getTasks().get(0);
            assertEquals("Do Lab", t1.getDescription());
            assertTrue(t1.isCompleted());

            Task t2 = taskList.getTasks().get(1);
            assertEquals("Buy groceries", t2.getDescription());
            assertFalse(t2.isCompleted());

        } catch (IOException e) {
            fail("Should not throw IOException");
        }
    }

}
