package com.example.demo.service;

import com.example.demo.entity.Coach;
import com.example.demo.repository.CoachRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CoachService {
    private final CoachRepository repo;

    public CoachService(CoachRepository repo) { this.repo = repo; }

    public List<Coach> findAll() { return repo.findAll(); }
    public Optional<Coach> findById(Integer id) { return repo.findById(id); }
    public Coach save(Coach c) { return repo.save(c); }
    public void deleteById(Integer id) {
        repo.deleteById(id);
    }
}

