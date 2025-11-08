package com.example.register.Service;

import com.example.register.dto.SectionClassDto;
import com.example.register.entity.Register;
import com.example.register.entity.SectionClass;
import com.example.register.entity.Student;
import com.example.register.repository.RegistrationRepository;
import com.example.register.repository.SectionClassRepository;
import com.example.register.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegistrationService {
    private final RegistrationRepository registrationRepository;
    private final SectionClassRepository sectionClassRepository;
    private final StudentRepository studentRepository;
    private final SemesterService semesterService;
    public RegistrationService(RegistrationRepository registrationRepository, SectionClassRepository sectionRepository, StudentRepository studentRepository, SemesterService semesterService) {
        this.registrationRepository = registrationRepository;
        this.sectionClassRepository = sectionRepository;
        this.studentRepository = studentRepository;
        this.semesterService = semesterService;
    }

    @Transactional
    public Register register(Long studentId, Long sectionId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        SectionClass section = sectionClassRepository.findById(sectionId).orElseThrow(() -> new RuntimeException("Section not found"));


        if (!section.getOpenForRegister()) throw new RuntimeException("Registration closed for this section");
        registrationRepository.findByStudentAndSectionClassAndStatus(student, section, "REGISTERED").ifPresent(r -> { throw new RuntimeException("Already registered"); });
        if (section.getQuantity() != null && section.getRegistered() != null && section.getRegistered() >= section.getQuantity()) throw new RuntimeException("Section full");


// TODO: schedule conflict checks

        Register r = new Register();
        r.setStudent(student);
        r.setSectionClass(section);
        r.setStatus("REGISTERED");
        Register saved = registrationRepository.save(r);
        section.incrementRegistered();
        sectionClassRepository.save(section);
        return saved;
    }

    @Transactional
    public void cancel(Long sectionClassId, Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        SectionClass section = sectionClassRepository.findById(sectionClassId).orElseThrow(() -> new RuntimeException("Section not found"));
        Register reg = registrationRepository.findByStudentAndSectionClassAndStatus(student, section, "REGISTERED").orElseThrow(() -> new RuntimeException("Registration not found"));
        reg.setStatus("CANCELED");
        registrationRepository.save(reg);
        section.decrementRegistered();
        sectionClassRepository.save(section);
    }


    @Transactional(readOnly = true)
    public List<SectionClassDto> getRegistered(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        return registrationRepository.findByStudentAndStatus(student, "REGISTERED").stream().map(r -> toDto(r.getSectionClass())).collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public List<SectionClassDto> getUnregistered(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        var sem = semesterService.getActiveSemester();
        var all = sectionClassRepository.findBySemester(sem);
        var regIds = registrationRepository.findByStudentAndStatus(student, "REGISTERED").stream().map(r -> r.getSectionClass().getId()).collect(Collectors.toSet());
        return all.stream().filter(s -> !regIds.contains(s.getId())).map(this::toDto).collect(Collectors.toList());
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
