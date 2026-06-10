package com.tit.tit_exam_workflow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow.service.CollegeExamService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private CollegeExamService collegeExamService;

    @PostMapping("/forward-form/{id}")
    public String forwardForm(
            @PathVariable int id) {

        Student student =
                new Student(
                        id,
                        "Akhil Mishra",
                        "01-01-2000");

        collegeExamService.forwardFormToRgpv(
                student);

        return "Form Forwarded To RGPV";
    }

    @PostMapping("/request-fees/{id}")
    public String requestFees(
            @PathVariable int id) {

        Student student =
                new Student(
                        id,
                        "Akhil Mishra",
                        "01-01-2000");

        collegeExamService.requestFees(
                student);

        return "RGPV Fees Requested";
    }
}
