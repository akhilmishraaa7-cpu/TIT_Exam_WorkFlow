package com.tit.tit_exam_workflow.authentication;
import com.tit.tit_exam_workflow.model.User;
import com.tit.tit_exam_workflow.util.AuditLogger;



public class LoginService {
    public boolean  login(User user , int enteredId , String enteredDob){
        if(user.getId() ==enteredId && 
        user.getDob().equals(enteredDob)){
            System.out.println("Login successful: " + user.getName());
            AuditLogger.log(user.getName() + " logged in");
            return true;
        }
        System.out.println("Invalid credentials");
        return false;

    }

}
