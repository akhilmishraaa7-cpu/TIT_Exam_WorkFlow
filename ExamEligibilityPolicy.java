package com.tit.tit_exam_workflow.policy;
import com.tit.tit_exam_workflow.model.Student;
import com.tit.tit_exam_workflow.model.StudentStatus;
public class ExamEligibilityPolicy {
    public boolean evalute(Student student){
        AttendancePolicy attendancePolicy = new AttendancePolicy();
        FeePolicy feePolicy = new FeePolicy();
        
        if(!attendancePolicy.check(student)){
            student.setRejectionReason("Attendance below 60%");
            student.setStatus(StudentStatus.NOT_ELIGIBLE);
            return false;
        }
        if (!feePolicy.check(student)){
            student.setRejectionReason("College fees not paid");
            student.setStatus(StudentStatus.NOT_ELIGIBLE);
            return false;
        }
        student.setStatus(StudentStatus.ELIGIBLE_AT_COLLEGE);
        return true;
    }
    

}
