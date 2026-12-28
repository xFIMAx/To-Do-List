package toDoList.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import toDoList.Model.Task;
import toDoList.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Task createTask(Task task) {
        return repository.save(task);
    }

    @Override
    public Task updateTask(Long id, Task task) {
        Task existing = repository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setTitle(task.getTitle());
        existing.setContent(task.getContent());
        existing.setPriority(task.getPriority());
        existing.setDone(task.getDone());
        return repository.save(existing);
    }

    @Override
    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Task markAsDone(Long id) {
        Task existing = repository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setDone(true);
        return repository.save(existing);
    }

    @Override
    public List<Task> getTasksByDone(Boolean done) {
        return repository.findByDone(done);
    }

    @Override
    public List<Task> getTasksByPriority(Integer priority) {
        return repository.findByPriority(priority);
    }
}
