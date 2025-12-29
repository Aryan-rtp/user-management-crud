package com.example.coursecrud.uicontroller;

import com.example.coursecrud.entity.Course;
import com.example.coursecrud.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui")
public class UserUIController {

    private final CourseRepository repository;

    public UserUIController(CourseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String viewUsers(Model model) {
        model.addAttribute("users", repository.findAll());
        return "users";
    }

    @PostMapping("/users")
    public String addUser(@RequestParam String username,
                          @RequestParam String email) {
        repository.save(new Course(username, email));
        return "redirect:/ui";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/ui";
    }
}
