package TaskTest;
import Task.Task;
import Task.TaskService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void testAddTask() {
        Task task = new Task("000001", "TaskName", "Description");
        assertDoesNotThrow(() -> taskService.addTask(task));
    }

    @Test
    void testAddDuplicateTask() {
        Task task = new Task("000001", "TaskName", "Description");
        taskService.addTask(task);
        assertThrows(IllegalArgumentException.class, () -> taskService.addTask(task));
    }

    @Test
    void testDeleteTask() {
        Task task = new Task("000001", "TaskName", "Description");
        taskService.addTask(task);
        taskService.deleteTask("000001");
        assertThrows(IllegalArgumentException.class, () -> taskService.deleteTask("000001"));
    }

    @Test
    void testUpdateTaskName() {
        Task task = new Task("000001", "TaskName", "Description");
        taskService.addTask(task);
        taskService.updateTaskName("000001", "NewName");
        assertEquals("NewName", task.getName());
    }

    @Test
    void testUpdateTaskDescription() {
        Task task = new Task("000001", "TaskName", "Description");
        taskService.addTask(task);
        taskService.updateTaskDescription("000001", "NewDescription");
        assertEquals("NewDescription", task.getDescription());
    }
}
