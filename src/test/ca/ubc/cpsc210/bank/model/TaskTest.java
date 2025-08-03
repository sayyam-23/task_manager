package ca.ubc.cpsc210.bank.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskTest {
    private Task task;

    @BeforeEach
    public void setup() {
        task = new Task("Finish Lab");

    } 

    @Test
    public void testConstructor() {
        assertEquals("Finish Lab", task.getDescription());
        assertFalse(task.isCompleted());
    }
    @Test
    public void testMarkComplete() {
        task.markComplete();
        assertTrue(task.isCompleted());
    }

    @Test
    public void testToString() {
        assertEquals("[ ] Finish Lab", task.toString());
        task.markComplete();
        assertEquals("[✓] Finish Lab", task.toString());
    }
}
