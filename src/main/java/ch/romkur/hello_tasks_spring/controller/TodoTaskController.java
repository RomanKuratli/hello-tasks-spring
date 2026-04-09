package ch.romkur.hello_tasks_spring.controller;

import ch.romkur.hello_tasks_spring.model.TodoTask;
import ch.romkur.hello_tasks_spring.repository.TodoListRepository;
import ch.romkur.hello_tasks_spring.repository.TodoTaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/todotasks")
class TodoTaskController {
    private final TodoTaskRepository taskRepo;

    public TodoTaskController(TodoListRepository listRepo, TodoTaskRepository taskRepo) {
        this.taskRepo = taskRepo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoTask> getTask(@PathVariable Long id) {
        var optTask = taskRepo.findById(id);
        return optTask.map(ResponseEntity::ok).
                orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TodoTask> updateTask(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        var optTask = taskRepo.findById(id);
        if (optTask.isEmpty()) return ResponseEntity.notFound().build();
        var task = optTask.get();
        boolean changed = false;
        if (updates.containsKey("is_done")) {
            boolean newVal = (boolean) updates.get("is_done");
            if (task.isDone() != newVal) {
                task.setDone(newVal);
                changed = true;
            }
        }
        // Evtl. weitere checks
        if (changed) {
            task = taskRepo.save(task);
        }
        return ResponseEntity.ok(task);
    }
}
