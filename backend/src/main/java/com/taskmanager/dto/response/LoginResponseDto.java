package com.taskmanager.dto.response;

public class LoginResponseDto {

    private Long userId;
    private String email;
    private String accessToken;
    private String tokenType;
    private long expiresIn;
    private String message;

    public LoginResponseDto() {
    }

    public LoginResponseDto(
            Long userId,
            String email,
            String accessToken,
            String tokenType,
            long expiresIn,
            String message) {

        this.userId = userId;
        this.email = email;
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
