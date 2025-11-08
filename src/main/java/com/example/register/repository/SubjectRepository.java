package com.example.register.repository;

import com.example.register.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findByAcademicYear(String academicYear);
    List<Subject> findByAcademicYearAndSemester(String academicYear, String semester);
}
