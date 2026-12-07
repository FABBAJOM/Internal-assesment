package com.ia.ia_base.models;

public class UserConfigurations {
    private int id;
    private String apiKey;
    private int UserId;

    public UserConfigurations(int id, String apiKey, int userId) {
        this.id = id;
        this.apiKey = apiKey;
        this.UserId = userId;
    }

    public UserConfigurations() {
    }

    public int getUserId() {
        return UserId;
    }

    public String getApiKey() {
        return apiKey;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public void setUserId(int userId) {
        UserId = userId;
    }

    @Override
    public String toString() {
        return "Api key";
    }
}
