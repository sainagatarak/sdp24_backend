package com.careerguidance.dto;

/**
 * Request body for POST /api/profile (create or update)
 */
public class ProfileRequest {

    private Long userId;
    private String education;
    private String skills;
    private String interests;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getInterests() { return interests; }
    public void setInterests(String interests) { this.interests = interests; }
}
