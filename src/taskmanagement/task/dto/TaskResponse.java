package taskmanagement.task.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskResponse {

    private String id;
    private String title;
    private String description;
    private String status;
    private String author;
    private String assignee;

    public enum Status {
        CREATED, IN_PROGRESS, COMPLETED
    }
}
