package com.basicaut.psotauth.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.basicaut.psotauth.model.Task;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final List<Task> tasklist = new ArrayList<>();

    @PostMapping
    public ResponseEntity<String> createTask(@RequestBody Task task){
        tasklist.add(task);
        return ResponseEntity.ok("Task Added: " + task.getTitle() + " - " + task.getDescription());
    }

    @GetMapping
    public ResponseEntity<List<Task>> getTasks(){
        return ResponseEntity.ok(tasklist);
    }

    @GetMapping("/public")
    public String publicEndpoint(){
        return "This is public Endpoint";
    }
}
