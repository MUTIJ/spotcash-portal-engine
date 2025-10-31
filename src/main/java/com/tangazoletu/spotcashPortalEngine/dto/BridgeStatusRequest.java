package com.tangazoletu.spotcashPortalEngine.dto;

public class BridgeStatusRequest {

    private String cell;
    private String restartBridgeStatus;

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getRestartBridgeStatus() {
        return restartBridgeStatus;
    }

    public void setRestartBridgeStatus(String restartBridgeStatus) {
        this.restartBridgeStatus = restartBridgeStatus;
    }
}
