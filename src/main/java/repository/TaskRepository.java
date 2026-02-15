package repository;

import config.DatabaseConnection;
import model.Priority;
import model.Task;
import model.TaskStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TaskRepository {


    public void save(Task task){

        String sql = """
                Insert into task(id,title,description,status,priority,created_at)
                values (?,?,?,?,?,?)
                """;

        try(Connection conn= DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        ) {
            stmt.setObject(1,task.getId());
            stmt.setString(2,task.getTitle());
            stmt.setString(3,task.getDescription());
            stmt.setString(4,task.getStatus().name());
            stmt.setString(5,task.getPriority().name());
            stmt.setObject(6,task.getCreatedAt());

            stmt.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException("DB kayit hatası",e);
        }
    }

    public List<Task> findAll(){
        String sql = """
                Select * from task
        """;

        List<Task> tasks = new ArrayList<>();

        try(Connection conn= DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                tasks.add(mapRow(rs));
            }

        }catch (SQLException e){
            throw new RuntimeException("DB okuma hatası" ,e);
        }
        return tasks;
    }

    public Optional<Task> findById(UUID id, Connection conn) throws SQLException {

        String sql = "SELECT * FROM task WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setObject(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }

                return Optional.empty();
            }
        }
    }


    public void update(Task task,Connection conn) throws SQLException {

        String sql = """
            UPDATE task
            SET title = ?,
                description = ?,
                status = ?,
                priority = ?
            WHERE id = ?
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, task.getTitle());
            stmt.setString(2, task.getDescription());
            stmt.setString(3, task.getStatus().name());
            stmt.setString(4, task.getPriority().name());
            stmt.setObject(5, task.getId());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("Update edilecek task bulunamadı");
            }

        } catch (SQLException e) {
            throw new RuntimeException("DB update hatası", e);
        }
    }

    public void insertAudit(UUID taskId,Connection conn) throws SQLException {
        String sql = """
                INSERT INTO task_audit(task_id,changed_at)
                VALUES (?,NOW())
        """;
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, taskId);
            stmt.executeUpdate();
        }
    }

    public void delete(UUID id) {

        String sql = "DELETE FROM task WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setObject(1, id);

            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new RuntimeException("Silinecek task bulunamadı!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("DB delete error", e);
        }
    }


    private Task mapRow(ResultSet rs) throws SQLException {

        UUID id = UUID.fromString(rs.getString("id"));
        return Task.restore(
                id,
                rs.getString("title"),
                rs.getString("description"),
                TaskStatus.valueOf(rs.getString("status")),
                Priority.valueOf(rs.getString("priority")),
                rs.getTimestamp("created_at").toLocalDateTime()
        );
    }

}
