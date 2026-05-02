package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> findAll() { return repo.findAll(); }

    public List<Student> search(String query) {
        if (query == null || query.isBlank()) return repo.findAll();
        return repo.search(query.trim());
    }

    public Student findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    public Student save(Student s) { return repo.save(s); }

    public void delete(Long id) { repo.deleteById(id); }

    public long countByStatus(String status) { return repo.findByStatus(status).size(); }

    public long countTotal() { return repo.count(); }
}
