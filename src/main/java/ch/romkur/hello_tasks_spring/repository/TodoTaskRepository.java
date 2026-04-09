package ch.romkur.hello_tasks_spring.repository;

import ch.romkur.hello_tasks_spring.model.TodoTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoTaskRepository extends JpaRepository<TodoTask, Long> {
}
