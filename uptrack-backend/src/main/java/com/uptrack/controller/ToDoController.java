package com.uptrack.controller;

import com.uptrack.model.ToDo;
import com.uptrack.service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class ToDoController {
    @Autowired
    private ToDoService toDoService;

    @GetMapping
    public List<ToDo> getAllToDoLists() {
        return toDoService.getAllToDoLists();
    }

    @GetMapping("/{id}")
    public ToDo getToDoListById(@PathVariable Long id) {
        return toDoService.getToDoListById(id);
    }

    @PostMapping
    public ToDo createToDoList(@RequestBody ToDo toDoList) {
        return toDoService.createToDoList(toDoList);
    }

    @DeleteMapping("/{id}")
    public void deleteToDoList(@PathVariable Long id) {
        toDoService.deleteToDoList(id);
    }
}
