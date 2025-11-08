package com.example.register.controller;

import com.example.register.Service.SectionClassService;
import com.example.register.dto.SectionClassDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lophocphan")
public class SectionClassController {
    private final SectionClassService sectionService;
    public SectionClassController(SectionClassService sectionService) {
        this.sectionService = sectionService;
    }

    @GetMapping
    public ResponseEntity<List<SectionClassDto>> all(@RequestParam(name = "nienkhoa", required = false) String academicYear,
                                                     @RequestParam(name = "hocky", required = false) Integer term) {
        return ResponseEntity.ok(sectionService.getAllSections(academicYear, term));
    }


    @GetMapping("/open")
    public ResponseEntity<List<SectionClassDto>> open() { return ResponseEntity.ok(sectionService.getOpenSections()); }


    @GetMapping("/{id}")
    public ResponseEntity<?> detail(@PathVariable Long id) {
        var dto = sectionService.getSection(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }
}
