package ca.ubc.cpsc210.bank.model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;


public class TaskListTest {
 private TaskList taskList;

    @BeforeEach
    public void setup() {
        taskList = new TaskList();
    }

    @Test
    public void testAddTask() {
        Task t = new Task("Read book");
        taskList.addTask(t);
        List<Task> tasks = taskList.getTasks();
        assertEquals(1, tasks.size());
        assertEquals("Read book", tasks.get(0).getDescription());
    }

    @Test
    public void testRemoveTaskValid() {
        Task t1 = new Task("A");
        Task t2 = new Task("B");
        taskList.addTask(t1);
        taskList.addTask(t2);
        taskList.removeTask(0);
        assertEquals(1, taskList.getTasks().size());
        assertEquals("B", taskList.getTasks().get(0).getDescription());
    }

    @Test
    public void testRemoveTaskInvalid() {
        taskList.addTask(new Task("Only one"));
        taskList.removeTask(5);  // out of bounds
        assertEquals(1, taskList.getTasks().size());
    }

    @Test
    public void testMarkTaskCompleteValid() {
        Task t = new Task("Go gym");
        taskList.addTask(t);
        taskList.markTaskComplete(0);
        assertTrue(taskList.getTasks().get(0).isCompleted());
    }

    @Test
    public void testMarkTaskCompleteInvalid() {
        taskList.addTask(new Task("Some task"));
        taskList.markTaskComplete(5);  // out of bounds
        assertFalse(taskList.getTasks().get(0).isCompleted());
    }

    @Test
    public void testCountCompletedAndIncomplete() {
        Task t1 = new Task("A");
        Task t2 = new Task("B");
        taskList.addTask(t1);
        taskList.addTask(t2);
        taskList.markTaskComplete(1);
        assertEquals(1, taskList.countCompleted());
        assertEquals(1, taskList.countIncomplete());
    }

}
