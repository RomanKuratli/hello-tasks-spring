package ch.romkur.hello_tasks_spring.controller;

import ch.romkur.hello_tasks_spring.repository.TodoListRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class WebController {
    private final TodoListRepository listRepo;

    public WebController (TodoListRepository listRepo) {
        this.listRepo = listRepo;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("lists", listRepo.findAll());
        return "index";
    }
}
