package com.careerguidance.dto;

/**
 * Request body for POST /api/register
 */
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String role;   // "USER" or "COUNSELOR" (ADMIN not allowed via API)
    private String documentPath; // URL or path to the uploaded document

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getDocumentPath() { return documentPath; }
    public void setDocumentPath(String documentPath) { this.documentPath = documentPath; }
}
