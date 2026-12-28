package toDoList.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import toDoList.Model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}

