package com.example.register.Service;

import com.example.register.entity.Subject;
import com.example.register.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;
    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }
    public List<Subject> getCourseByAcademicYear(String academicYear) {
        if (academicYear == null || academicYear.isBlank()) {
            throw new IllegalArgumentException("Niên khóa không được để trống");
        } else {
            return subjectRepository.findByAcademicYear(academicYear);
        }
    }
    public List<Subject> getCourseByAcademicYearAndSemester(String academicYear, String semester) {
        if (academicYear == null || academicYear.isBlank()) {
            throw new IllegalArgumentException("Niên khóa không được để trống");
        }
        if (semester == null || semester.isBlank()) {
            return subjectRepository.findByAcademicYear(academicYear);
        }
        return subjectRepository.findByAcademicYearAndSemester(academicYear, semester);
    }
}
