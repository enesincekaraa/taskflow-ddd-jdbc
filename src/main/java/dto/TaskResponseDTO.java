package dto;

import model.Priority;
import model.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class TaskResponseDTO {
    private UUID id;
    private String title;
    private TaskStatus status;
    private Priority priority;
    private LocalDateTime createdAt;

    public TaskResponseDTO(UUID id,
                           String title,
                           TaskStatus status,
                           Priority priority,
                           LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.status = status;
        this.priority = priority;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public TaskStatus getStatus() { return status; }
    public Priority getPriority() { return priority; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
