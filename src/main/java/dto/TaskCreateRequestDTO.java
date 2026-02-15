package dto;

import model.Priority;

public class TaskCreateRequestDTO {

    private String title;
    private String description;
    private Priority priority;

    public TaskCreateRequestDTO(String title, String description, Priority priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

}
