
package com.studyroom.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class DoubtSession {

    private int doubtId;
    private int studentId;

    // Integer allows NULL when no helper has been assigned.
    private Integer helperId;

    private String subject;
    private String question;
    private LocalDate preferredDate;
    private LocalTime preferredTime;
    private String status;

    public DoubtSession() {
    }

    public DoubtSession(int studentId, String subject, String question,
                        LocalDate preferredDate, LocalTime preferredTime) {

        this.studentId = studentId;
        this.subject = subject;
        this.question = question;
        this.preferredDate = preferredDate;
        this.preferredTime = preferredTime;
        this.status = "Open";
    }

    public int getDoubtId() {
        return doubtId;
    }

    public void setDoubtId(int doubtId) {
        this.doubtId = doubtId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public Integer getHelperId() {
        return helperId;
    }

    public void setHelperId(Integer helperId) {
        this.helperId = helperId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public LocalDate getPreferredDate() {
        return preferredDate;
    }

    public void setPreferredDate(LocalDate preferredDate) {
        this.preferredDate = preferredDate;
    }

    public LocalTime getPreferredTime() {
        return preferredTime;
    }

    public void setPreferredTime(LocalTime preferredTime) {
        this.preferredTime = preferredTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
