package com.example.register.controller;

import com.example.register.Service.SemesterService;
import com.example.register.entity.Semester;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/semesters")
public class SemesterController {
    private final SemesterService semesterService;
    public SemesterController(SemesterService semesterService) {
        this.semesterService = semesterService;
    }
    @GetMapping("/current")
    public ResponseEntity<?> current(){
        Semester s = semesterService.getActiveSemester();
        return ResponseEntity.ok(s);
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> all() {
        return ResponseEntity.ok(semesterService.getAllSemesters());
    }
}
