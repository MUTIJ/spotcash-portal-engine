package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigInteger;

@Entity
@Table(name = "SP_SERVICE_SUB_REMINDERS")
public class SpServiceSubReminders {

    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_SERVICE_SUB_REMINDERS_SEQ")
    @SequenceGenerator(name = "SP_SERVICE_SUB_REMINDERS_SEQ", sequenceName = "SP_SERVICE_SUB_REMINDERS_SEQ", allocationSize = 1)
    @Id
    @Column(name = "ID")
    private BigInteger id;
    @Basic
    @Column(name = "SERVICE_ID")
    private BigInteger serviceId;
    @Basic
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Basic
    @Column(name = "COUNT")
    private BigInteger count;
    @Basic
    @Column(name = "FREQUENCYINMINS")
    private BigInteger frequencyinmins;

    @Basic
    @Column(name = "STATUS")
    private BigInteger status;


    public BigInteger getServiceId() {
        return serviceId;
    }

    public void setServiceId(BigInteger serviceId) {
        this.serviceId = serviceId;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public BigInteger getCount() {
        return count;
    }

    public void setCount(BigInteger count) {
        this.count = count;
    }

    public BigInteger getFrequencyinmins() {
        return frequencyinmins;
    }

    public void setFrequencyinmins(BigInteger frequencyinmins) {
        this.frequencyinmins = frequencyinmins;
    }

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        SpServiceSubReminders that = (SpServiceSubReminders) o;

        if (serviceId != null ? !serviceId.equals(that.serviceId) : that.serviceId != null) return false;
        if (clientId != null ? !clientId.equals(that.clientId) : that.clientId != null) return false;
        if (count != null ? !count.equals(that.count) : that.count != null) return false;
        if (frequencyinmins != null ? !frequencyinmins.equals(that.frequencyinmins) : that.frequencyinmins != null)
            return false;
        if (id != null ? !id.equals(that.id) : that.id != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = serviceId != null ? serviceId.hashCode() : 0;
        result = 31 * result + (clientId != null ? clientId.hashCode() : 0);
        result = 31 * result + (count != null ? count.hashCode() : 0);
        result = 31 * result + (frequencyinmins != null ? frequencyinmins.hashCode() : 0);
        result = 31 * result + (id != null ? id.hashCode() : 0);
        return result;
    }
}
