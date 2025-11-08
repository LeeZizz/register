package com.example.register.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.Instant;

@Entity
@Table(name = "registers", uniqueConstraints = @UniqueConstraint(columnNames = {"student_id","section_id"}))
public class Register {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "section_class_id", nullable = false)
    private SectionClass sectionClass;

    private String status; // "REGISTERED", "DROPPED"
    private Instant createdAt;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public SectionClass getSectionClass() {
        return sectionClass;
    }

    public void setSectionClass(SectionClass sectionClass) {
        this.sectionClass = sectionClass;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @PrePersist
    private void prePersist() {
        createdAt = Instant.now();
    }



}