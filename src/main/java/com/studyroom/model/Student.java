
package com.studyroom.model;

public class Student {

    private int studentId;
    private String fullName;
    private String email;
    private String course;

    public Student() {
    }

    public Student(int studentId, String fullName,
                   String email, String course) {

        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.course = course;
    }

    public Student(String fullName, String email,
                   String course) {

        this.fullName = fullName;
        this.email = email;
        this.course = course;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {

        return "\nStudent ID: " + studentId
             + "\nName: " + fullName
             + "\nEmail: " + email
             + "\nCourse: " + course;
    }
}
