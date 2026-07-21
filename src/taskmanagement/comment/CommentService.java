package taskmanagement.comment;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import taskmanagement.task.Task;
import taskmanagement.task.TaskService;
import taskmanagement.task.dto.CommentRequest;
import taskmanagement.task.dto.CommentResponse;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final TaskService taskService;

    private final CommentMapper mapper;

    private final CommentRepository repository;

    @Transactional
    public CommentResponse createComment(Long taskId, CommentRequest request, String username) {
        Task task = taskService.getById(taskId);
        Comment comment = new Comment();
        comment.setTask(task);
        comment.setText(request.text());
        comment.setAuthor(username);
        comment.setCreatedAt(Instant.now());
        repository.save(comment);
        return mapper.toResponse(comment);
    }

    public List<CommentResponse> findAllComments(Long taskId) {
        Task task = taskService.getById(taskId);
        return repository.findAllByTaskId(task.getId(), Sort.by("createdAt").descending()).stream().map(mapper::toResponse).toList();
    }
}
