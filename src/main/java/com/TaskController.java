package com.nirmal.taskmanager;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class TaskController {

    @GetMapping("/tasks")
    public List<Map<String, String>> getTasks() {
        return List.of(
                Map.of("id", "1", "title", "Learn Spring Boot"),
                Map.of("id", "2", "title", "Build my first API"),
                Map.of("id", "3", "title", "Upload project to GitHub")
        );
    }
    @GetMapping("/tasks/1")
    public Map<String, String> getTask1() {
        return Map.of("id", "1", "title", "Learn Spring Boot Updated");
    }
    @GetMapping("/tasks/2")
    public Map<String, String> getTask2() {
        return Map.of("id", "2", "title", "Build my first API Updated");
    }
    @GetMapping("/tasks/3")
    public Map<String, String> getTask3() {
        return Map.of("id", "3", "title", "Upload project to GitHub Updated");
    }

}