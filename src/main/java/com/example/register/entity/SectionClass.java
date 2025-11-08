package com.example.register.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "section_classes")
public class SectionClass {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String sectionClassCode;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "semester_id", nullable = false)
    private Semester semester;

    private String lecturer;
    private String timeInfo;
    private String room;
    private Boolean openForRegister = true;
    private Integer quantity;
    private Integer registered=0;

    public void incrementRegistered() { this.registered = (this.registered == null ? 1 : this.registered + 1); }
    public void decrementRegistered() { this.registered = (this.registered == null || this.registered == 0) ? 0 : this.registered - 1; }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSectionClassCode() {
        return sectionClassCode;
    }

    public void setSectionClassCode(String sectionClassCode) {
        this.sectionClassCode = sectionClassCode;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Semester getSemester() {
        return semester;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public String getLecturer() {
        return lecturer;
    }

    public void setLecturer(String lecturer) {
        this.lecturer = lecturer;
    }

    public String getTimeInfo() {
        return timeInfo;
    }

    public void setTimeInfo(String timeInfo) {
        this.timeInfo = timeInfo;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public Boolean getOpenForRegister() {
        return openForRegister;
    }

    public void setOpenForRegister(Boolean openForRegister) {
        this.openForRegister = openForRegister;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getRegistered() {
        return registered;
    }

    public void setRegistered(Integer registered) {
        this.registered = registered;
    }
}
