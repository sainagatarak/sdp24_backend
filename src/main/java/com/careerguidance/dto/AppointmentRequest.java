package com.careerguidance.dto;

/**
 * Request body for POST /api/appointments
 */
public class AppointmentRequest {

    private Long userId;
    private Long counselorId;
    private String date;    // ISO date string e.g. "2026-04-10"
    private String time;    // e.g. "10:00 AM"
    private String topic;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCounselorId() { return counselorId; }
    public void setCounselorId(Long counselorId) { this.counselorId = counselorId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
}
