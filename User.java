package com.tit.tit_exam_workflow.model;
public abstract class User {
    protected  int id;
    protected String name;
    protected String dob;

    public User (int  id , String name , String dob) {
        this.id = id;  
        this.name = name;
        this.dob = dob;

    }

    public  int getId(){return id; }
    public String getName() {return name;}
    public String getDob() {return dob;}
}
