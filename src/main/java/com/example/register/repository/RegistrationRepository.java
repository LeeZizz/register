package com.example.register.repository;

import com.example.register.entity.Register;
import com.example.register.entity.SectionClass;
import com.example.register.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface RegistrationRepository extends JpaRepository<Register, Long> {
    List<Register> findByStudentAndStatus(Student student, String status);
    Optional<Register> findByStudentAndSectionClassAndStatus(Student student, SectionClass sectionClass, String status);
    List<Register> findByStudent(Student student);
    List<Register> findByStudentId(int studentId);
}
