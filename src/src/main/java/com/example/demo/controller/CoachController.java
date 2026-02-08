package com.example.demo.controller;

import com.example.demo.entity.Coach;
import com.example.demo.service.CoachService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coaches")
public class CoachController {

    private final CoachService service;

    public CoachController(CoachService service) {
        this.service = service;
    }

    // 🟢 GET — получить всех тренеров
    @GetMapping
    public ResponseEntity<List<Coach>> getAllCoaches() {
        List<Coach> coaches = service.findAll();
        return ResponseEntity.ok(coaches);
    }

    // 🟢 POST — добавить нового тренера
    @PostMapping
    public ResponseEntity<Coach> create(@RequestBody Coach coach) {
        Coach savedCoach = service.save(coach);
        return ResponseEntity.ok(savedCoach);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) { // Was Long
        service.deleteById(id); // Call correct method
        return ResponseEntity.noContent().build();
    }

}