package taskmanagement.task.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(@NotBlank String title, @NotBlank String description) {
    public enum Status {
        CREATED, IN_PROGRESS, COMPLETED
    }
}
