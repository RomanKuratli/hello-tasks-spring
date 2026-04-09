package ch.romkur.hello_tasks_spring.controller;

import ch.romkur.hello_tasks_spring.repository.TodoListRepository;
import ch.romkur.hello_tasks_spring.repository.TodoTaskRepository;
import ch.romkur.hello_tasks_spring.model.TodoList;
import ch.romkur.hello_tasks_spring.model.TodoTask;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/todolists")
class TodoListController {
    private final TodoListRepository listRepo;
    private final TodoTaskRepository taskRepo;

    public TodoListController(TodoListRepository listRepo, TodoTaskRepository taskRepo) {
        this.listRepo = listRepo;
        this.taskRepo = taskRepo;
    }

    @GetMapping
    public List<TodoList> getAllLists() {
        return listRepo.findAll();
    }

    @PostMapping
    public TodoList createList(@RequestBody TodoList list) {
        return listRepo.save(list);
    }

    @PostMapping("/{listId}/tasks")
    public ResponseEntity<TodoTask> createTask(@PathVariable Long listId, @RequestBody TodoTask task) {
        return listRepo.findById(listId).map(list -> {
            task.setTodoList(list);
            return ResponseEntity.status(201).body(taskRepo.save(task));
        }).orElse(ResponseEntity.notFound().build());
    }
}
