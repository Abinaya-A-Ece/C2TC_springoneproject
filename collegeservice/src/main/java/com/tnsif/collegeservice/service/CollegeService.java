package com.tnsif.collegeservice.service;

import com.tnsif.collegeservice.entity.College;
import com.tnsif.collegeservice.repository.CollegeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollegeService {

    private final CollegeRepository repository;

    public CollegeService(CollegeRepository repository) {
        this.repository = repository;
    }

    public List<College> getAllColleges() {
        return repository.findAll();
    }

    public College getCollegeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public College saveCollege(College college) {
        return repository.save(college);
    }

    public void deleteCollege(Long id) {
        repository.deleteById(id);
    }
}