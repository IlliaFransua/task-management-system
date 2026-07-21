package taskmanagement.comment;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import taskmanagement.task.dto.CommentRequest;
import taskmanagement.task.dto.CommentResponse;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService service;

    @PostMapping("/api/tasks/{taskId}/comments")
    public CommentResponse createComment(@PathVariable Long taskId, @RequestBody @Valid CommentRequest request, @AuthenticationPrincipal String username) {
        return service.createComment(taskId, request, username);
    }

    @GetMapping("/api/tasks/{taskId}/comments")
    public List<CommentResponse> findAllComments(@PathVariable Long taskId) {
        return service.findAllComments(taskId);
    }
}
