package ca.ubc.cpsc210.bank.model;

import ca.ubc.cpsc210.bank.model.Task;
import ca.ubc.cpsc210.bank.model.TaskList;
import persistence.JsonWriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for saving (writing) TaskList to a file
 */
public class JsonWriterTest {

    private TaskList taskList;
    private static final String TEST_FILE_PATH = "./data/testWriterTaskList.json";

    @BeforeEach
    public void setup() {
        taskList = new TaskList();
        Task task = new Task("Write Phase 2 Tests");
        taskList.addTask(task);
    }

    @Test
    public void testWriteTaskListToFile() {
        JsonWriter writer = new JsonWriter(TEST_FILE_PATH);
        try {
            writer.open();
            writer.write(taskList);
            writer.close();

            File file = new File(TEST_FILE_PATH);
            assertTrue(file.exists(), "File should exist after writing.");
        } catch (FileNotFoundException e) {
            fail("Writing failed: FileNotFoundException thrown");
        }
    }
}
