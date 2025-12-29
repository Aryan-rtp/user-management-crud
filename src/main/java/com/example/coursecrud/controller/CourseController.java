package com.example.coursecrud.controller;

import com.example.coursecrud.entity.Course;
import com.example.coursecrud.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // POST /users
    @PostMapping
    public Course createUser(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    // GET /users
    @GetMapping
    public List<Course> getAllUsers() {
        return courseRepository.findAll();
    }

    // PUT /users/{id}
    @PutMapping("/{id}")
    public Course updateUser(@PathVariable Long id, @RequestBody Course updatedUser) {
        Course user = courseRepository.findById(id).orElseThrow();
        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());
        return courseRepository.save(user);
    }

    // DELETE /users/{id}
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        courseRepository.deleteById(id);
    }
}
