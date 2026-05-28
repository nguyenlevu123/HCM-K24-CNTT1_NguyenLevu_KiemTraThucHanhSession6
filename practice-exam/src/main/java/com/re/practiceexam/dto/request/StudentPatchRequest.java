package com.re.practiceexam.dto.request;

public class StudentPatchRequest {

    private String fullName;

    private String email;

    private Double gpa;

    public StudentPatchRequest() {
    }

    public StudentPatchRequest(String fullName, String email, Double gpa) {
        this.fullName = fullName;
        this.email = email;
        this.gpa = gpa;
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

    public Double getGpa() {
        return gpa;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }
}
