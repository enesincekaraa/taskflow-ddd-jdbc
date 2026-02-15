package dto;

import model.Priority;
import model.TaskStatus;

import java.util.UUID;

public class TaskUpdateRequestDTO {
    private UUID id;
    private String title;
    private String description;
    private Priority priority;

    public TaskUpdateRequestDTO(UUID id,
                                String title,
                                String description,
                                Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
}
