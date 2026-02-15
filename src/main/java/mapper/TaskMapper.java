package mapper;

import dto.TaskCreateRequestDTO;
import dto.TaskResponseDTO;
import model.Task;

public class TaskMapper {

    public static Task toEntity(TaskCreateRequestDTO req) {
        return Task.create(
                req.getTitle(),
                req.getDescription(),
                req.getPriority()
        );
    }

    public static TaskResponseDTO toDTO(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getStatus(),
                task.getPriority(),
                task.getCreatedAt()
        );
    }
}
