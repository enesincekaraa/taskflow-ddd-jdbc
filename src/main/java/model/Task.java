package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Task {

    private final UUID id;
    private String title;
    private String description;
    private TaskStatus status;
    private Priority priority;
    private final LocalDateTime createdAt;

    private Task(UUID id,String title, String description, TaskStatus status, Priority priority, LocalDateTime createdAt) {
        this.id =id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.createdAt = createdAt;
    }

    public static Task create(String title, String description,  Priority priority) {
        validateTitle(title);
        validatePriority(priority);

        return new Task(
                UUID.randomUUID(),
                title,
                description,
                TaskStatus.TODO,
                priority,
                LocalDateTime.now());
    }

    public void update (String title,String description, Priority priority) {
        validateTitle(title);
        validatePriority(priority);

        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public static Task restore(UUID id,
                               String title,
                               String description,
                               TaskStatus status,
                               Priority priority,
                               LocalDateTime createdAt)
    {
        if (id == null) { throw new IllegalArgumentException("id cannot be null"); }
        if (createdAt == null) { throw new IllegalArgumentException("createdAt cannot be null"); }
        validateTitle(title);
        validatePriority(priority);
        return new Task(id, title, description, status, priority, createdAt);
    }

    public void changeStatus(TaskStatus newStatus) {
        if (this.status==TaskStatus.DONE) {
            throw  new IllegalStateException("Cannot change status to DONE");
        }
        if (this.status == TaskStatus.TODO && newStatus == TaskStatus.DONE) {
            throw  new IllegalStateException("Cannot change status to DONE");
        }
        this.status = newStatus;

    }

    private static void validateTitle(String title) {
        if (title==null || title.isBlank())
            throw new IllegalStateException("Title cannot be empty");
    }
    private static void validatePriority(Priority priority) {
        if (priority==null)
            throw new IllegalStateException("Priority cannot be empty");
    }

    public UUID getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public TaskStatus getStatus() {
        return status;
    }
    public Priority getPriority() {
        return priority;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", status=" + status +
                ", priority=" + priority +
                '}';
    }
}

