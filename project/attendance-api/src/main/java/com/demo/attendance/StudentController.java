package com.demo.attendance;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/attendance")
    public String attendance() {
        return "Student Attendance API created by OpenClaw!";
    }
}