package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_CUSTOMER_SERVICE_LIMITS")
@NamedQueries({
        @NamedQuery(name = "SpCustomerServiceLimit.findAll", query = "SELECT s FROM SpCustomerServiceLimit s"),
        @NamedQuery(name = "SpCustomerServiceLimit.findId", query = "SELECT s FROM SpCustomerServiceLimit s WHERE s.id = :id"),
        @NamedQuery(name = "SpCustomerServiceLimit.findMsisdn", query = "SELECT s FROM SpCustomerServiceLimit s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpCustomerServiceLimit.findClientId", query = "SELECT s FROM SpCustomerServiceLimit s WHERE s.clientId = :clientId"),
})
public class SpCustomerServiceLimit {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "MSISDN")
    private String msisdn;
    @Size(max = 255)
    @Column(name = "CUSTOMER_NAME")
    private String customerName;
    @Column(name = "SERVICE_ID")
    private BigInteger serviceId;
    @Column(name = "MIN_AMOUNT")
    private BigDecimal minAmount;
    @Column(name = "MAX_AMOUNT")
    private BigDecimal maxAmount;
    @Column(name = "MAX_DAILY")
    private BigInteger maxDaily;
    @Column(name = "STATUS")
    private BigInteger status;
    @Column(name = "CREATED_BY")
    private BigInteger createdBy;
    @Column(name = "UPDATED_BY")
    private BigInteger updatedBy;
    @Column(name = "CREATED_AT")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @Column(name = "LAST_UPDATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;
    @Column(name = "ACTION")
    private BigInteger action;


    public SpCustomerServiceLimit() {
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

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigInteger getServiceId() {
        return serviceId;
    }

    public void setServiceId(BigInteger serviceId) {
        this.serviceId = serviceId;
    }

    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }

    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }

    public BigInteger getMaxDaily() {
        return maxDaily;
    }

    public void setMaxDaily(BigInteger maxDaily) {
        this.maxDaily = maxDaily;
    }

    public BigInteger getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(BigInteger createdBy) {
        this.createdBy = createdBy;
    }

    public BigInteger getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(BigInteger updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Date lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public BigInteger getAction() {
        return action;
    }

    public void setAction(BigInteger action) {
        this.action = action;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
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
        if (!(object instanceof SpCustomerServiceLimit)) {
            return false;
        }
        SpCustomerServiceLimit other = (SpCustomerServiceLimit) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SpCustomerServiceLimit{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", msisdn='" + msisdn + '\'' +
                ", customerName='" + customerName + '\'' +
                ", serviceId=" + serviceId +
                ", minAmount=" + minAmount +
                ", maxAmount=" + maxAmount +
                ", maxDaily=" + maxDaily +
                ", status=" + status +
                ", createdBy=" + createdBy +
                ", updatedBy=" + updatedBy +
                ", createdAt=" + createdAt +
                ", lastUpdated=" + lastUpdated +
                ", action=" + action +
                '}';
    }
}
