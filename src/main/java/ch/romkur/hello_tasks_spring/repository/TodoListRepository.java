package ch.romkur.hello_tasks_spring.repository;

import ch.romkur.hello_tasks_spring.model.TodoList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoListRepository extends JpaRepository<TodoList, Long> {
}
