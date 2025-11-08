package com.example.register.repository;

import com.example.register.entity.SectionClass;
import com.example.register.entity.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Repository
public interface SectionClassRepository extends JpaRepository<SectionClass, Long> {
    List<SectionClass> findBySemester(Semester semester);
    List<SectionClass> findBySemesterAndOpenForRegisterTrue(Semester semester);

}
