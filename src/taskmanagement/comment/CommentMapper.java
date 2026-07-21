package taskmanagement.comment;

import org.springframework.stereotype.Component;
import taskmanagement.task.dto.CommentResponse;

@Component
public class CommentMapper {

    public CommentResponse toResponse(Comment comment) {
        String id = comment.getId().toString();
        String taskId = comment.getTask().getId().toString();
        return new CommentResponse(id, taskId, comment.getText(), comment.getAuthor());
    }
}
