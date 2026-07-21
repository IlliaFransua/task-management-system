package taskmanagement.task;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import taskmanagement.task.dto.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @GetMapping("/api/tasks")
    public List<TaskResponseWithComments> findAllTasks(@RequestParam(required = false) String author, @RequestParam(required = false) String assignee) {
        return service.findAll(author, assignee);
    }

    @PostMapping("/api/tasks")
    public TaskResponse create(@RequestBody @Valid TaskRequest request, @AuthenticationPrincipal String username) {
        return service.create(request, username);
    }

    @PutMapping("/api/tasks/{taskId}/assign")
    public TaskResponse assign(@PathVariable Long taskId, @RequestBody @Valid AssignRequest request, @AuthenticationPrincipal String username) {
        return service.assign(taskId, request, username);
    }

    @PutMapping("/api/tasks/{taskId}/status")
    public TaskResponse changeStatus(@PathVariable Long taskId, @RequestBody @Valid StatusRequest request, @AuthenticationPrincipal String username) {
        return service.changeStatus(taskId, request, username);
    }
}
