package ch.romkur.hello_tasks_spring.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "todo_list")
public class TodoList {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    @OneToMany(
            mappedBy = "todoList",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER)
    private List<TodoTask> tasks = new ArrayList<>();
}
