package TaskManagerAPI.service;


import TaskManagerAPI.model.Task;
import TaskManagerAPI.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public Task createTask(Task task) {
        return repo.save(task);
    }
    public Task updateTask(Long id, Task updatedTask){
        Task existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        existing.setTitle(updatedTask.getTitle());
        existing.setCompleted(updatedTask.isCompleted());
        return repo.save(existing);
    }
    public void deleteTask(Long id) {
        repo.deleteById(id);
    }




}
