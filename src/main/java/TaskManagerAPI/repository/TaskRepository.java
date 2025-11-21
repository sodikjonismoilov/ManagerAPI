package TaskManagerAPI.repository;

import TaskManagerAPI.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
