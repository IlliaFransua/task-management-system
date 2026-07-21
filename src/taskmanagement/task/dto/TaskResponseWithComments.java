package taskmanagement.task.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TaskResponseWithComments extends TaskResponse {

    @JsonProperty("total_comments")
    private long totalComments;
}

