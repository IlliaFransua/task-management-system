package taskmanagement.task;

import org.springframework.stereotype.Component;
import taskmanagement.task.dto.TaskRequest;
import taskmanagement.task.dto.TaskResponse;
import taskmanagement.task.dto.TaskResponseWithComments;

import java.time.Instant;

@Component
public class TaskMapper {

    public TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId().toString());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus().name());
        response.setAuthor(task.getAuthor().toLowerCase());
        response.setAssignee(task.getAssignee());
        return response;
    }

    public TaskResponseWithComments toResponse(Task task, long totalComments) {
        TaskResponseWithComments response = new TaskResponseWithComments();
        response.setId(task.getId().toString());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus().name());
        response.setAuthor(task.getAuthor().toLowerCase());
        response.setAssignee(task.getAssignee());
        response.setTotalComments(totalComments);
        return response;
    }

    public Task toEntity(TaskRequest request, Task.Status status, String author, String assignee, Instant createdAt) {
        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(status);
        task.setAuthor(author);
        task.setCreatedAt(createdAt);
        task.setAssignee(assignee);
        return task;
    }
}
