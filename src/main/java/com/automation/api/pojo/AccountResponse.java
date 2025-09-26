package com.automation.api.pojo;

/**
 * POJO for account creation API response.
 */
public class AccountResponse {
    private String status;
    private String message;
    private String userId;

    // Getters and setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
