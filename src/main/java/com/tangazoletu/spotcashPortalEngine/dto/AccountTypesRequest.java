package com.tangazoletu.spotcashPortalEngine.dto;

public class AccountTypesRequest {

    private  String intrash;
    private String action;
    private String cell;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    private long id;
    private String title;
    private String description;
    private String thirdPartyId;

    // Constructor
    public AccountTypesRequest(String action, String cell, String title, String description, String thirdPartyId) {
        this.action = action;
        this.cell = cell;
        this.title = title;
        this.description = description;
        this.thirdPartyId = thirdPartyId;
    }

    // Getters and Setters
    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getThirdPartyId() {
        return thirdPartyId;
    }

    public void setThirdPartyId(String thirdPartyId) {
        this.thirdPartyId = thirdPartyId;
    }

    // toString() method
    @Override
    public String toString() {
        return "AccountTypesRequest{" +
                "action='" + action + '\'' +
                ", cell='" + cell + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", thirdPartyId='" + thirdPartyId + '\'' +
                '}';
    }


}
