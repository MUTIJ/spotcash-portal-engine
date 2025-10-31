package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;


@Entity
@Table(name = "SP_CLIENTS_PUSH_BALANCES")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpClientsView.findAll", query = "SELECT s FROM SpClientsView s"),
        @NamedQuery(name = "SpClientsView.findById", query = "SELECT s FROM SpClientsView s WHERE s.id = :id"),
        @NamedQuery(name = "SpClientsView.findByClientId", query = "SELECT s FROM SpClientsView s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "SpClientsView.findByClientName", query = "SELECT s FROM SpClientsView s WHERE s.clientName = :clientName"),
        @NamedQuery(name = "SpClientsView.findByBulksmsId", query = "SELECT s FROM SpClientsView s WHERE s.bulksmsId = :bulksmsId"),
        @NamedQuery(name = "SpClientsView.findByPasskey", query = "SELECT s FROM SpClientsView s WHERE s.passkey = :passkey"),
        @NamedQuery(name = "SpClientsView.findByPushBalances", query = "SELECT s FROM SpClientsView s WHERE s.clientType = :clientType"),
        @NamedQuery(name = "SpClientsView.updateStatusByClientId", query = "UPDATE SpClientsView SET restartBridgeStatus = :restartBridgeStatus WHERE clientId = :clientId")

})
public class SpClientsView implements Serializable {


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

    @Size(max = 255)
    @Column(name = "BULKSMS_ID")
    private String bulksmsId;
    @Size(max = 255)
    @Column(name = "PASSKEY")
    private String passkey;

    @Size(max = 255)
    @Column(name = "SENDING_NUMBER")
    private String sendingNumber;

    @Size(max = 255)
    @Column(name = "PUSH_BALANCES")
    private String pushBalances;


    @Size(max = 10)
    @Column(name = "RESTART_BRIDGE_STATUS")
    private BigInteger restartBridgeStatus;

    public String getClientType() {
        return clientType;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    @Size(max = 255)
    @Column(name = "CLIENT_TYPE")
    private String clientType;

    public BigInteger getRestartBridgeStatus() {
        return restartBridgeStatus;
    }

    public void setRestartBridgeStatus(BigInteger restartBridgeStatus) {
        this.restartBridgeStatus = restartBridgeStatus;
    }

    public SpClientsView() {
    }
    public SpClientsView(BigDecimal id) {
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

    public String getBulksmsId() {
        return bulksmsId;
    }

    public void setBulksmsId(String bulksmsId) {
        this.bulksmsId = bulksmsId;
    }

    public String getPasskey() {
        return passkey;
    }

    public void setPasskey(String passkey) {
        this.passkey = passkey;
    }

    public String getSendingNumber() {
        return sendingNumber;
    }

    public void setSendingNumber(String sendingNumber) {
        this.sendingNumber = sendingNumber;
    }

    public String getPushBalances() {
        return pushBalances;
    }

    public void setPushBalances(String pushBalances) {
        this.pushBalances = pushBalances;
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
        if (!(object instanceof SpClientsView)) {
            return false;
        }
        SpClientsView other = (SpClientsView) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.SpClients[ id=" + id + " ]";
    }

    // @Override
    // public String toString() {
    //     return "SpClients{" + "id=" + id + ", clientId=" + clientId + ", clientName=" + clientName + ", shortCode=" + shortCode + ", bulksmsId=" + bulksmsId + ", passkey=" + passkey + ", msisdn=" + msisdn + ", email=" + email + ", bridgeStatus=" + bridgeStatus + ", activeStatus=" + activeStatus + ", intrash=" + intrash + ", dateCreated=" + dateCreated + ", sendAlert=" + sendAlert + ", businessCatId=" + businessCatId + ", businessRegionId=" + businessRegionId + ", website=" + website + ", contactPerson=" + contactPerson + ", lowerLimit=" + lowerLimit + ", upperLimit=" + upperLimit + ", smsAlert=" + smsAlert + ", emailAlert=" + emailAlert + ", smsAlertNo=" + smsAlertNo + ", emailAlertAddr=" + emailAlertAddr + ", sendingNumber=" + sendingNumber + ", expireAfter=" + expireAfter + ", ipAddress=" + ipAddress + ", useIp=" + useIp + ", postalAddr=" + postalAddr + ", bankName=" + bankName + ", accountNumber=" + accountNumber + ", bankBranch=" + bankBranch + ", paybill=" + paybill + ", bulksmsPasskey=" + bulksmsPasskey + ", accountName=" + accountName + ", clientType=" + clientType + '}';
    // }
}
