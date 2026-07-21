package taskmanagement.task.dto;

import jakarta.validation.constraints.NotNull;

public record StatusRequest(@NotNull Status status) {
    public enum Status {
        CREATED, IN_PROGRESS, COMPLETED
    }
}
