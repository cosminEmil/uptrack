package com.uptrack.service;

import com.uptrack.model.ToDo;
import com.uptrack.repository.ITaskRepository;
import com.uptrack.repository.IToDoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoService {
    @Autowired
    private IToDoRepository toDoRepository;
    public List<ToDo> getAllToDoLists() {
        return toDoRepository.findAll();
    }

    public ToDo getToDoListById(Long id) {
        return toDoRepository.findById(id).orElse(null);
    }

    public ToDo createToDoList(ToDo toDoList) {
        return toDoRepository.save(toDoList);
    }

    public void deleteToDoList(Long id) {
        toDoRepository.deleteById(id);
    }
}
