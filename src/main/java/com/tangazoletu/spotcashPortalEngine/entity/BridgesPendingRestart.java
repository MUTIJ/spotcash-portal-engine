/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigInteger;

/**
 *
 * @author kimeli
 */
@Entity
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "BridgesPendingRestart.findAll", query = "SELECT s FROM BridgesPendingRestart s")
})
@Table(name = "BRIDGES_PENDING_RESTART")
public class BridgesPendingRestart {
     private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigInteger id;
    
    @Column(name = "CLIENT_ID")
    private BigInteger clientId
            ;
    @Column(name = "BRIDGE_PATH")
    private String  bridgePath;
    
    @Size(max = 10)
    @Column(name = "RESTART_BRIDGE_STATUS")
    private BigInteger restartBridgeStatus;
    
    @Column(name = "HOST_URL")
    private String  hostUrl;

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getBridgePath() {
        return bridgePath;
    }

    public void setBridgePath(String bridgePath) {
        this.bridgePath = bridgePath;
    }

    public BigInteger getRestartBridgeStatus() {
        return restartBridgeStatus;
    }

    public void setRestartBridgeStatus(BigInteger restartBridgeStatus) {
        this.restartBridgeStatus = restartBridgeStatus;
    }

    public String getHostUrl() {
        return hostUrl;
    }

    public void setHostUrl(String hostUrl) {
        this.hostUrl = hostUrl;
    }
    
}
