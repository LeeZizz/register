package com.example.register.dto;

public class SectionClassDto {
    public Long id;
    public String sectionClassCode;
    public String subjectCode;
    public String subjectName;
    // use Integer so null can be represented when subject is missing
    public Integer subjectCredits;
    public String semesterCode;
    public String lecturer;
    public String timeInfo;
    public String room;
    public Boolean openForRegister = true;
    public int quantity;
    public int Registered=0;
}
