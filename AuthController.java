package com.tit.tit_exam_workflow.controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
     @PostMapping("/login")
    public String login(
            @RequestParam int id,
            @RequestParam String dob) {

        return "Login Successful";
    }

    
}
