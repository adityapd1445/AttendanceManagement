package com.ams.models;

import java.util.Date;

public class Attendance {
    private String attendanceId;
    private String studentId;
    private String classId;
    private String subjectName;
    private Date date;
    private String status; // PRESENT, ABSENT
    private String markedBy;
    
    public Attendance() {}
    
    public Attendance(String attendanceId, String studentId, String classId, 
                     String subjectName, Date date, String status, String markedBy) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.classId = classId;
        this.subjectName = subjectName;
        this.date = date;
        this.status = status;
        this.markedBy = markedBy;
    }
    
    // Getters and Setters
    public String getAttendanceId() {
        return attendanceId;
    }
    
    public void setAttendanceId(String attendanceId) {
        this.attendanceId = attendanceId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getClassId() {
        return classId;
    }
    
    public void setClassId(String classId) {
        this.classId = classId;
    }
    
    public String getSubjectName() {
        return subjectName;
    }
    
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getMarkedBy() {
        return markedBy;
    }
    
    public void setMarkedBy(String markedBy) {
        this.markedBy = markedBy;
    }
}