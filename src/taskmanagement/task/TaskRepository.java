package taskmanagement.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("SELECT t FROM Task t WHERE (:author IS NULL OR LOWER(t.author) = LOWER(:author))" +
            "AND (:assignee IS NULL OR LOWER(t.assignee) = LOWER(:assignee)) ORDER BY t.createdAt DESC")
    List<Task> find(String author, String assignee);
}
