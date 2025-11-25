package com.petadoption.model;

import java.sql.Timestamp;

public class Application {
    private int applicationId;
    private int userId;
    private int petId;
    private Timestamp applicationDate;
    private String status;
    private String message;
    private Timestamp reviewedDate;

    public Application() {
    }

    public Application(int applicationId, int userId, int petId, Timestamp applicationDate,
                      String status, String message, Timestamp reviewedDate) {
        this.applicationId = applicationId;
        this.userId = userId;
        this.petId = petId;
        this.applicationDate = applicationDate;
        this.status = status;
        this.message = message;
        this.reviewedDate = reviewedDate;
    }

    public Application(int userId, int petId, String status, String message) {
        this.userId = userId;
        this.petId = petId;
        this.status = status;
        this.message = message;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public Timestamp getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Timestamp applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Timestamp getReviewedDate() {
        return reviewedDate;
    }

    public void setReviewedDate(Timestamp reviewedDate) {
        this.reviewedDate = reviewedDate;
    }

    @Override
    public String toString() {
        return "Application{" +
                "applicationId=" + applicationId +
                ", userId=" + userId +
                ", petId=" + petId +
                ", applicationDate=" + applicationDate +
                ", status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", reviewedDate=" + reviewedDate +
                '}';
    }
}
