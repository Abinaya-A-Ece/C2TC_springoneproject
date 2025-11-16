package com.tnsif.collegeservice.controller;

import com.tnsif.collegeservice.entity.College;
import com.tnsif.collegeservice.service.CollegeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    private final CollegeService service;

    public CollegeController(CollegeService service) {
        this.service = service;
    }

    @GetMapping
    public List<College> getAllColleges() {
        return service.getAllColleges();
    }

    @GetMapping("/{id}")
    public College getCollegeById(@PathVariable Long id) {
        return service.getCollegeById(id);
    }

    @PostMapping
    public College createCollege(@RequestBody College college) {
        return service.saveCollege(college);
    }

    @DeleteMapping("/{id}")
    public void deleteCollege(@PathVariable Long id) {
        service.deleteCollege(id);
    }
}