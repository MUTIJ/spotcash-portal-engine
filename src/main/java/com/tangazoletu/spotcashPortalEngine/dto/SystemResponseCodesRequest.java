package com.tangazoletu.spotcashPortalEngine.dto;

public class SystemResponseCodesRequest {

    private String cell;
    private String message;
    private String action;

    // Getters and Setters

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
