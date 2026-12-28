package toDoList.Service;

import java.util.List;
import toDoList.Model.Task;

public interface TaskService {
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    Task createTask(Task task);
    Task updateTask(Long id, Task task);
    void deleteTask(Long id);
    Task markAsDone(Long id);
    List<Task> getTasksByDone(Boolean done);
    List<Task> getTasksByPriority(Integer priority);
}
