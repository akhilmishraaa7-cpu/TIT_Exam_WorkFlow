package com.tit.tit_exam_workflow.service;

import org.springframework.stereotype.Service;

import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow. model.StudentStatus;
import com.tit.tit_exam_workflow.util.AuditLogger;

@Service
public class RGPVService {
    public void payExamFees(Student student) {

        if(student.getStatus() ==
                StudentStatus.RGPV_FEES_PENDING) {

            student.setStatus(
                StudentStatus.RGPV_FEES_PAID
            );

            AuditLogger.log("RGPV exam fees paid");
        }
    }


    public void generateAdmitCard(Student student) {
        if (student.getStatus() == StudentStatus.RGPV_FEES_PAID) {
            student.setStatus(StudentStatus.ADMIT_CARD_GENERATED);
            System.out.println("Admit Card Generated");
            AuditLogger.log("Admit Card Generated");
        }

    }

}
