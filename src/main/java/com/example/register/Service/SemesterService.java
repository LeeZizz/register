package com.example.register.Service;

import com.example.register.entity.Semester;
import com.example.register.repository.SemesterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SemesterService {
    private final SemesterRepository semesterRepository;

    public SemesterService(SemesterRepository semesterRepository) {
        this.semesterRepository = semesterRepository;
    }
    public Semester getActiveSemester() {
        return semesterRepository.findByActiveTrue().orElse(null);
    }
    public List<Semester> getAllSemesters() {
        return semesterRepository.findAllByOrderByAcademicYearDescTermAsc();
    }
}
