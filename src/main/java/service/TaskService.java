package service;

import config.DatabaseConnection;
import dto.TaskCreateRequestDTO;
import dto.TaskResponseDTO;
import dto.TaskUpdateRequestDTO;
import mapper.TaskMapper;
import model.Task;
import model.TaskStatus;
import repository.TaskRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;


public class TaskService {
    private final TaskRepository repository;
    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskResponseDTO createTask(TaskCreateRequestDTO req) {
        Task task = TaskMapper.toEntity(req);
        repository.save(task);
        return TaskMapper.toDTO(task);
    }

    public List<TaskResponseDTO> findAll() {
        List<Task> tasks = repository.findAll();
        return tasks.stream().map(TaskMapper::toDTO).toList();
    }
    public TaskResponseDTO findById(UUID id) {
        Connection conn = null;
        try {
            conn=DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            Task task = repository.findById(id,conn).orElseThrow(
                    ()-> new RuntimeException("Task with id " + id + " not found")
            );
            return TaskMapper.toDTO(task);
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw new RuntimeException("Transaction failure");
        }finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

            }
        }

    }
    public void deleteById(UUID id) {
        repository.delete(id);
    }

    public TaskResponseDTO update(TaskUpdateRequestDTO req) {
       Connection conn = null;
       try {
           conn=DatabaseConnection.getConnection();
           conn.setAutoCommit(false);
           Task task = repository.findById(req.getId(),conn).orElseThrow(
                   ()-> new RuntimeException("Task with id " + req.getId() + " not found")
           );
           task.update(
                   req.getTitle(),
                   req.getDescription(),
                   req.getPriority());
           repository.update(task,conn);
           repository.insertAudit(task.getId(),conn);
           conn.commit();
           return TaskMapper.toDTO(task);

       } catch (Exception e) {
           if (conn != null) {
               try {
                   conn.rollback();
               } catch (SQLException ex) {
                   ex.printStackTrace();
               }
           }
           throw new RuntimeException("Transaction failure");
       }finally {
           if (conn != null) {
               try {
                   conn.setAutoCommit(true);
                   conn.close();
               } catch (SQLException ex) {
                   ex.printStackTrace();
               }

           }
       }
    }

    public TaskResponseDTO changeStatusWithAudit(UUID id, TaskStatus newStatus) {
        Connection conn = null;

        try {
            conn= DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            Task task = repository.findById(id,conn).orElseThrow(
                    ()-> new RuntimeException("Task with id " + id + " not found")
            );
            task.changeStatus(newStatus);
            repository.update(task,conn);
            repository.insertAudit(task.getId(),conn);

            conn.commit();
            return TaskMapper.toDTO(task);


        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw new RuntimeException("Transaction failure");
        }finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

            }
        }
    }


}
