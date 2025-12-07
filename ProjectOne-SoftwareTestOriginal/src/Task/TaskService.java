package Task;

import java.util.HashMap;
import java.util.Map;

public class TaskService {
    private final Map<String, Task> taskList = new HashMap<>();

    public void addTask(Task task) {
        if (taskList.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists.");
        }
        taskList.put(task.getTaskId(), task);
    }

    public void deleteTask(String taskId) {
        if (!taskList.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        taskList.remove(taskId);
    }

    public void updateTaskName(String taskId, String name) {
        Task task = taskList.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        task.setName(name);
    }

    public void updateTaskDescription(String taskId, String description) {
        Task task = taskList.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        task.setDescription(description);
    }
}

