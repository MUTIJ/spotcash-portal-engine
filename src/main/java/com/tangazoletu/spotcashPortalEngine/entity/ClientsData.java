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
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author mwendwakelvin
 */
@Entity
@Table(name = "CLIENTS_DATA")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "ClientsData.findAll", query = "SELECT s FROM ClientsData s"),
        @NamedQuery(name = "ClientsData.findById", query = "SELECT s FROM ClientsData s WHERE s.id = :id"),
        @NamedQuery(name = "ClientsData.findByClientId", query = "SELECT s FROM ClientsData s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "ClientsData.findByClientName", query = "SELECT s FROM ClientsData s WHERE s.clientName = :clientName"),
        @NamedQuery(name = "ClientsData.findByActiveStatus", query = "SELECT s FROM ClientsData s WHERE s.activeStatus = :activeStatus"),
        @NamedQuery(name = "ClientsData.findByIntrash", query = "SELECT s FROM ClientsData s WHERE s.intrash = :intrash"),
        @NamedQuery(name = "ClientsData.updateStatusByClientId", query = "UPDATE ClientsData SET restartBridgeStatus = :restartBridgeStatus WHERE clientId = :clientId")
})
public class ClientsData implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Size(max = 255)
    @Column(name = "CLIENT_NAME")
    private String clientName;
    @Column(name = "ACTIVE_STATUS")
    private BigInteger activeStatus;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String intrash;
    @Size(max = 10)
    @Column(name = "RESTART_BRIDGE_STATUS")
    private BigInteger restartBridgeStatus;
    @Column(name = "MSISDN")
    private String msisdn;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "WEBSITE")
    private String website;
    @Column(name = "POSTAL_ADDR")
    private String postalAddr;
    
    public ClientsData() {
    }

    public ClientsData(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public BigInteger getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(BigInteger activeStatus) {
        this.activeStatus = activeStatus;
    }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public BigInteger getRestartBridgeStatus() {
        return restartBridgeStatus;
    }

    public void setRestartBridgeStatus(BigInteger restartBridgeStatus) {
        this.restartBridgeStatus = restartBridgeStatus;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ClientsData)) {
            return false;
        }
        ClientsData other = (ClientsData) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.ClientsData[ id=" + id + " ]";
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getPostalAddr() {
        return postalAddr;
    }

    public void setPostalAddr(String postalAddr) {
        this.postalAddr = postalAddr;
    }
    
    
}