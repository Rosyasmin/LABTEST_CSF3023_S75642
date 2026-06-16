/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.bean;
import java.io.Serializable;

public class SessionBean implements Serializable {
    private int session_id;
    private String student_name;
    private String branch_location;
    private String lesson_type;
    private String status;

    public SessionBean() {}

    public int getId() { return session_id; }
    public void setId(int id) { this.session_id = id; }

    public String getStudentName() { return student_name; }
    public void setStudentName(String student_name) { this.student_name = student_name; }

    public String getBranchLocation() { return branch_location; }
    public void setBranchLocation(String branch_location) { this.branch_location = branch_location; }

    public String getLessonType() { return lesson_type; }
    public void setLessonType(String lesson_type) { this.lesson_type = lesson_type; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    }
