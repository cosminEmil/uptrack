package com.uptrack.service;

import com.uptrack.model.Day;
import com.uptrack.repository.IDayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DayService {
    @Autowired
    private IDayRepository dayRepository;

    public List<Day> getAllDays() {
        return dayRepository.findAll();
    }

    public Day getDayById(Long id) {
        return dayRepository.findById(id).orElse(null);
    }

    public Day createDay(Day day) {
        return dayRepository.save(day);
    }

    public void deleteDay(Long id) {
        dayRepository.deleteById(id);
    }
}
