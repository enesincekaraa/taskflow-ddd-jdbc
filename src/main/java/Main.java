import dto.TaskResponseDTO;
import model.Priority;
import model.Task;
import model.TaskStatus;
import repository.TaskRepository;
import service.TaskService;

import java.util.List;

public class Main {
    public static void main(String[] args){
        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);

        Task task = Task.create(
                "Core Java Projesi",
                "Bugün resultset çalış",
                Priority.HIGH
        );
        repository.save(task);
        System.out.println("Task kaydedildi" + task.toString());

        service.changeStatusWithAudit(task.getId(), TaskStatus.IN_PROGRESS);



        List<Task> tasksList = repository.findAll();
        System.out.println("Task Listesi" + tasksList);

        TaskResponseDTO taskResponseDTO = service.findById(task.getId());

        System.out.println("Task " + taskResponseDTO);


    }
}
