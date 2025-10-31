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
import java.util.Date;

/**
 *
 * @author moha
 */
@Entity
@Table(name = "CUSTOMER_CHANNEL_SUBSCRIPTIONS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CustomerChannelSubscriptions.findAll", query = "SELECT c FROM CustomerChannelSubscriptions c"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findById", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.id = :id"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByAccesschannelId", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.accesschannelId = :accesschannelId"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByMessageCode", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.messageCode = :messageCode"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByStatus", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.status = :status"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByDateCreated", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.dateCreated = :dateCreated"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByClientId", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.clientId = :clientId"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByMsisdn", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.msisdn = :msisdn"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByIdNumber", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.idNumber = :idNumber"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByChannelReg", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.channelReg = :channelReg"),
    @NamedQuery(name = "CustomerChannelSubscriptions.findByCustomerId", query = "SELECT c FROM CustomerChannelSubscriptions c WHERE c.customerId = :customerId")})
public class CustomerChannelSubscriptions implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "CUSTOMER_CHANNEL_SUBSCRIPTIONS_SEQ")
    @SequenceGenerator(name = "CUSTOMER_CHANNEL_SUBSCRIPTIONS_SEQ", sequenceName = "CUSTOMER_CHANNEL_SUBSCRIPTIONS_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "MSISDN")
    private String msisdn;
    @Column(name = "IDNUMBER")
    private String idNumber;
    @Column(name = "ACCESSCHANNEL_ID")
    private BigInteger accesschannelId;
    @Column(name = "CHANNEL_REG")
    private BigInteger channelReg;
    @Size(max = 255)
    @Column(name = "MESSAGE_CODE")
    private String messageCode;
    @Column(name = "STATUS")
    private BigInteger status;
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;
    @Size(max = 255)
    @Column(name = "CUSTOMER_ID")
    private String customerId;

    public CustomerChannelSubscriptions() {
    }

    public CustomerChannelSubscriptions(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getAccesschannelId() {
        return accesschannelId;
    }

    public void setAccesschannelId(BigInteger accesschannelId) {
        this.accesschannelId = accesschannelId;
    }

    public String getMessageCode() {
        return messageCode;
    }

    public void setMessageCode(String messageCode) {
        this.messageCode = messageCode;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public BigInteger getChannelReg() {
        return channelReg;
    }

    public void setChannelReg(BigInteger channelReg) {
        this.channelReg = channelReg;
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
        if (!(object instanceof CustomerChannelSubscriptions)) {
            return false;
        }
        CustomerChannelSubscriptions other = (CustomerChannelSubscriptions) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.CustomerChannelSubscriptions[ id=" + id + " ]";
    }
    
}
