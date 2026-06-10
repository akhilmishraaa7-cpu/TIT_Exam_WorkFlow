package com.tit.tit_exam_workflow.policy;
import com.tit.tit_exam_workflow.model.Student;
public class FeePolicy {
    public boolean  check(Student student){
        return student.isCollegeFeesPaid();
    }

}
