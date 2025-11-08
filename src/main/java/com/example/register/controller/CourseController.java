package com.example.register.controller;

import com.example.register.Service.SubjectService;
import com.example.register.entity.Subject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/monhoc")
public class CourseController {
    private final SubjectService subjectService;
    public CourseController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }
    @GetMapping
    public ResponseEntity<List<Subject>> list(@RequestParam(name = "nienkhoa", required = false) String academicYear) {
        return ResponseEntity.ok(subjectService.getCourseByAcademicYear(academicYear));
    }

    @GetMapping("/semester")
    public ResponseEntity<List<Subject>> filter(
            @RequestParam(name = "nienkhoa", required = false) String academicYear,
            @RequestParam(name = "hocky", required = false) String semester
    ) {
        return ResponseEntity.ok(
                subjectService.getCourseByAcademicYearAndSemester(academicYear, semester)
        );
    }
}
