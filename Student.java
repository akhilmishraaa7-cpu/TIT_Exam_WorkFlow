package com.tit.tit_exam_workflow.model;
public class Student extends User {
    private int attendance;
    private boolean collegeFeesPaid;
    private StudentStatus status;
    private String rejectionReason;

    public Student(int id , String name , String dob) {
        super(id , name , dob);
        this.status = StudentStatus.NOT_ELIGIBLE;
    }

    public  int getAttendance(){
        return attendance;
    }

    public void setAttendance(int attendance){
        this.attendance = attendance;
    }

   public  boolean isCollegeFeesPaid(){
    return collegeFeesPaid;
   } 

   public void setCollegeFeesPaid(boolean collegeFeesPaid){
    this.collegeFeesPaid = collegeFeesPaid;
   }
   public StudentStatus getStatus() {
    return  status;
   }

   public void setStatus(StudentStatus status){
    this.status =status;

   }

   public String getRejectionReason(String rejectionReason){
       return rejectionReason;
   }

   public void setRejectionReason(String rejectionReason) {
    this.rejectionReason = rejectionReason;
       
   }

}
