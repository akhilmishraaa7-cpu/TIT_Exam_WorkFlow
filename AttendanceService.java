package com.tit.tit_exam_workflow.service;
import org.springframework.stereotype.Service;

import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow.util.AuditLogger;

@Service
public class AttendanceService {
    public void markAttendance(Student student , int attendance){
        student.setAttendance(attendance);
        AuditLogger.log("Attendance marked:" +attendance+ "%");
        
    }

}
