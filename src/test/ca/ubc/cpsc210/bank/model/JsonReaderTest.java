package ca.ubc.cpsc210.bank.model;

import ca.ubc.cpsc210.bank.model.Task;
import ca.ubc.cpsc210.bank.model.TaskList;
import persistence.JsonReader;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for loading (reading) TaskList from a file
 */
public class JsonReaderTest {

    private static final String TEST_FILE_PATH = "./data/testWriterTaskList.json";

    @Test
    public void testReadTaskListFromFile() {
        JsonReader reader = new JsonReader(TEST_FILE_PATH);

        try {
            TaskList list = reader.read();

            assertEquals(1, list.getTasks().size());

            Task task = list.getTasks().get(0);
            assertEquals("Write Phase 2 Tests", task.getDescription());
            assertFalse(task.isCompleted());

        } catch (IOException e) {
            fail("Reading failed: IOException thrown");
        }
    }
}
