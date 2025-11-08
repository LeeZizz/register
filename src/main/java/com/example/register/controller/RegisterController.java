package com.example.register.controller;

import com.example.register.Service.RegistrationService;
import com.example.register.Service.StudentService;
import com.example.register.dto.SectionClassDto;
import com.example.register.entity.Register;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dangky")
public class RegisterController {
    private final RegistrationService registrationService;
    private final StudentService studentService;


    public RegisterController(RegistrationService registrationService, StudentService studentService) {
        this.registrationService = registrationService;
        this.studentService = studentService;
    }


    // register using studentUsername (in real app get from JWT token)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        Long studentId = Long.valueOf(body.get("studentId"));
        Long sectionId = Long.valueOf(body.get("lopHocPhanId"));
        Register r = registrationService.register(studentId, sectionId);
        return ResponseEntity.ok(Map.of("message", "Đăng ký thành công", "registrationId", r.getId()));
    }


    @DeleteMapping("/cancelRegistration")
    public ResponseEntity<?> cancel(@RequestParam Long studentId, @RequestParam Long sectionClassId) {
        registrationService.cancel(studentId, sectionClassId);
        return ResponseEntity.ok(Map.of("message", "Hủy đăng ký thành công"));
    }


    @GetMapping("/getListRegistered")
    public ResponseEntity<List<SectionClassDto>> registered(@RequestParam Long studentId) {
        return ResponseEntity.ok(registrationService.getRegistered(studentId));
    }


    @GetMapping("/getListUnregistered")
    public ResponseEntity<List<SectionClassDto>> unregistered(@RequestParam Long studentId) {
        return ResponseEntity.ok(registrationService.getUnregistered(studentId));
    }
}
