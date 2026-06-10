package com.tit.tit_exam_workflow.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow.model.StudentStatus;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        Student student =
                new Student(
                        id,
                        "Akhil Mishra",
                        "01-01-2000");

        student.setAttendance(85);
        student.setCollegeFeesPaid(true);
        student.setStatus(StudentStatus.ELIGIBLE_AT_COLLEGE);

        return student;
    }

    @GetMapping("/{id}/status")
    public String getStatus(
            @PathVariable int id) {

        Student student =
                new Student(
                        id,
                        "Akhil Mishra",
                        "01-01-2000");

        return student.getStatus().toString();
    }

    @GetMapping("/{id}/admit-card")
    public String admitCard(
            @PathVariable int id) {

        return "Admit Card Generated";
    }
}