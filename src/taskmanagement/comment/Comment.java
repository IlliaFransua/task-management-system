package taskmanagement.comment;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import taskmanagement.task.Task;

import java.time.Instant;

@Entity
@Table(name = "comments")
@Getter
@Setter
public class Comment {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @NotBlank
    private String text;

    @Email
    @NotBlank
    private String author;

    @NotNull
    @Column(nullable = false)
    private Instant createdAt;
}
