package com.tit.tit_exam_workflow.service;

import org.springframework.stereotype.Service;

import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow.model.StudentStatus;
import com.tit.tit_exam_workflow.util.AuditLogger;

@Service
public class CollegeExamService {
    public void forwardFormToRgpv(Student student) {
        student.setStatus(StudentStatus.EXAM_FORM_FORWARDED_TO_RGPV);
        AuditLogger.log("Exam form forwarded to RGPV");
    }

    public void requestFees(Student student) {

        if (student.getStatus() == StudentStatus.EXAM_FORM_FORWARDED_TO_RGPV) {
            student.setStatus(
                    StudentStatus.RGPV_FEES_PENDING);

            AuditLogger.log("RGPV fees requested");
        }
    }

}
