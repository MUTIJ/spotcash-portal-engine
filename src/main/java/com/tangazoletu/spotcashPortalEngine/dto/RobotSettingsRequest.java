package com.tangazoletu.spotcashPortalEngine.dto;

public class RobotSettingsRequest {

    private String username;
    private String password;
    private String orgname;
    private String accessurl;
    private String refreshrate;
    private String pagetimeout;
    private String cell;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOrgname() {
        return orgname;
    }

    public void setOrgname(String orgname) {
        this.orgname = orgname;
    }

    public String getAccessurl() {
        return accessurl;
    }

    public void setAccessurl(String accessurl) {
        this.accessurl = accessurl;
    }

    public String getRefreshrate() {
        return refreshrate;
    }

    public void setRefreshrate(String refreshrate) {
        this.refreshrate = refreshrate;
    }

    public String getPagetimeout() {
        return pagetimeout;
    }

    public void setPagetimeout(String pagetimeout) {
        this.pagetimeout = pagetimeout;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

}
