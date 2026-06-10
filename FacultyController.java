package com.tit.tit_exam_workflow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow.service.AttendanceService;

@RestController
@RequestMapping("/api/faculty")
@CrossOrigin(origins = "*")
public class FacultyController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/attendance")
    public String markAttendance() {

        Student student =
                new Student(
                        101,
                        "Akhil Mishra",
                        "15-09-2005");

        attendanceService.markAttendance(
                student,
                85);

        return "Attendance Updated";
    }
}