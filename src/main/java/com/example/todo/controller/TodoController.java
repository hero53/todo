package com.example.todo.controller;

import com.example.todo.dto.TodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.sevice.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class TodoController {
    private TodoService todoService;
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAllTodos() {
        return ResponseEntity.ok(todoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.findById(id));
    }
    @PostMapping
    public ResponseEntity<TodoResponse> create(@Valid @RequestBody TodoRequest todoRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(todoService.create(todoRequest));
    }

    @PostMapping("/batch")
    public ResponseEntity<List<TodoResponse>> createAll(@Valid @RequestBody List<TodoRequest> todoRequest){
        List<TodoResponse> responses = todoService.saveAll(todoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(responses);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<TodoResponse> update(@PathVariable Long id,@Valid @RequestBody TodoRequest todoRequest){
        return ResponseEntity.ok(todoService.update(id,todoRequest));
    }

    @PostMapping("/toggle/{id}")
    public ResponseEntity<TodoResponse> toggleStatus(@PathVariable long id){
        return ResponseEntity.ok(todoService.toggleStatus(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TodoResponse> delete(@PathVariable Long id){
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    //filtre
}
