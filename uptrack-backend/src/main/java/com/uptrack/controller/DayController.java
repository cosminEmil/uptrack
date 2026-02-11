package com.uptrack.controller;

import com.uptrack.model.Day;
import com.uptrack.service.DayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/days")
public class DayController {
    @Autowired
    private DayService dayService;

    @GetMapping
    public List<Day> getAllDays() {
        return dayService.getAllDays();
    }

    @GetMapping("/{id}")
    public Day getDayById(Long id) {
        return dayService.getDayById(id);
    }

    @PostMapping
    public Day createDay(Day day) {
        return dayService.createDay(day);
    }

    @DeleteMapping("/{id}")
    public void deleteDay(Long id) {
        dayService.deleteDay(id);
    }
}
