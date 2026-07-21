package taskmanagement.task;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import taskmanagement.account.AccountService;
import taskmanagement.comment.CommentRepository;
import taskmanagement.task.dto.*;

import java.time.Instant;
import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    private final TaskMapper mapper;

    private final AccountService accountService;

    private final CommentRepository commentRepository;

    @Transactional
    public TaskResponse create(TaskRequest request, String author) {
        Task task = mapper.toEntity(request, Task.Status.CREATED, author, "none", Instant.now());
        repository.save(task);
        return mapper.toResponse(task);
    }

    public List<TaskResponseWithComments> findAll(String author, String assignee) {
        return repository.find(author, assignee).stream().map(task -> mapper.toResponse(task, commentRepository.countByTaskId(task.getId()))).toList(); // N+1
    }

    @Transactional
    public TaskResponse assign(Long taskId, AssignRequest request, String author) {
        Task task = getById(taskId);
        if (!task.getAuthor().equalsIgnoreCase(author) && !task.getAssignee().equalsIgnoreCase(author)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        if (request.assignee().equals("none")) {
            task.setAssignee("none");
        } else {
            Pattern regex = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
            if (!regex.matcher(request.assignee()).matches()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            if (!accountService.existsByEmailIgnoreCase(request.assignee())) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND);
            }
            task.setAssignee(request.assignee());
        }
        return mapper.toResponse(task);
    }

    @Transactional
    public TaskResponse changeStatus(Long taskId, StatusRequest request, String username) {
        Task task = getById(taskId);
        if (!task.getAuthor().equals(username) && !task.getAssignee().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        task.setStatus(Task.Status.valueOf(request.status().name()));
        return mapper.toResponse(task);
    }

    public Task getById(Long taskId) {
        return repository.findById(taskId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
