package com.example.register.Service;

import com.example.register.dto.SectionClassDto;
import com.example.register.entity.SectionClass;
import com.example.register.entity.Semester;
import com.example.register.repository.SectionClassRepository;
import com.example.register.repository.SemesterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SectionClassService {
    private final SectionClassRepository sectionClassRepository;
    private final SemesterService semesterService;

    public SectionClassService(SectionClassRepository sectionClassRepository, SemesterService semesterService) {
        this.sectionClassRepository = sectionClassRepository;
        this.semesterService = semesterService;
    }

    @Transactional(readOnly = true)
    public List<SectionClassDto>getAllSections(String academmicYear, Integer term ){
        if(academmicYear==null || term==null){
            return sectionClassRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
        }
        Semester sem = semesterService.getActiveSemester();
        if(!sem.getAcademicYear().equals(academmicYear) || sem.getTerm().equals(term)){

        }
        return sectionClassRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<SectionClassDto> getOpenSections() {
        Semester sem = semesterService.getActiveSemester();
        return sectionClassRepository.findBySemesterAndOpenForRegisterTrue(sem).stream().map(this::toDto).collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public SectionClassDto getSection(Long id) {
        return sectionClassRepository.findById(id).map(this::toDto).orElse(null);
    }


    private SectionClassDto toDto(SectionClass s) {
        SectionClassDto d = new SectionClassDto();
        d.id = s.getId();
        d.sectionClassCode = s.getSectionClassCode();
        d.subjectCode = s.getSubject() == null ? null : s.getSubject().getSubjectCode();
        d.subjectName = s.getSubject() == null ? null : s.getSubject().getName();
        d.subjectCredits = s.getSubject() == null ? null : s.getSubject().getCredits();
        d.lecturer = s.getLecturer();
        d.timeInfo = s.getTimeInfo();
        d.room = s.getRoom();
        d.quantity = s.getQuantity();
        d.Registered = s.getRegistered();
        d.openForRegister = s.getOpenForRegister();
        d.semesterCode = s.getSemester() == null ? null : s.getSemester().getCode();
        return d;
    }



}
