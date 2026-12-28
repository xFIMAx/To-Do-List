package toDoList.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import toDoList.Model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDone(Boolean done);
    List<Task> findByPriority(Integer priority);

    Task markAsDone(Long id);
    List<Task> getTasksByDone(Boolean done);
    List<Task> getTasksByPriority(Integer priority);


}

